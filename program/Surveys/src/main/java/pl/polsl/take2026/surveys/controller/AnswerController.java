package pl.polsl.take2026.surveys.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polsl.take2026.surveys.dto.AnswerDTO;
import pl.polsl.take2026.surveys.dto.AnswerRequestDTO;
import pl.polsl.take2026.surveys.entity.Answer;
import pl.polsl.take2026.surveys.entity.Question;
import pl.polsl.take2026.surveys.repository.AnswerRepository;
import pl.polsl.take2026.surveys.repository.StudentRepository;
import pl.polsl.take2026.surveys.repository.QuestionRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final StudentRepository studentRepository;
    private final QuestionRepository questionRepository;

    @GetMapping
    public ResponseEntity<CollectionModel<AnswerDTO>> getAllAnswers() {
        List<AnswerDTO> responsesDTO = answerRepository.findAll().stream()
                .map(AnswerDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(responsesDTO));
    }

    @PostMapping
    public ResponseEntity<AnswerDTO> createAnswer(
            @RequestParam UUID studentId,
            @RequestParam UUID questionId,
            @RequestBody Answer answerDetails) {

        return studentRepository.findById(studentId).flatMap(student ->
                questionRepository.findById(questionId).map(question -> {

                    Answer answer = new Answer();
                    answer.setContent(answerDetails.getContent());
                    answer.setStudent(student);
                    answer.setQuestion(question);

                    Answer savedAnswer = answerRepository.save(answer);
                    return new ResponseEntity<>(new AnswerDTO(savedAnswer), HttpStatus.CREATED);
                })
        ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping("/student/{studentId}/bulk")
    public ResponseEntity<CollectionModel<AnswerDTO>> submitMultipleAnswers(
            @PathVariable UUID studentId,
            @RequestBody List<AnswerRequestDTO> answerRequests) {

        return studentRepository.findById(studentId).map(student -> {

            List<Answer> answersToSave = answerRequests.stream().map(req -> {
                Question question = questionRepository.findById(req.getQuestionId()).orElse(null);

                Answer answer = new Answer();
                answer.setContent(req.getContent());
                answer.setStudent(student);
                answer.setQuestion(question);
                return answer;
            }).collect(Collectors.toList());

            answersToSave.removeIf(a -> a.getQuestion() == null);

            List<Answer> savedAnswers = (List<Answer>) answerRepository.saveAll(answersToSave);

            List<AnswerDTO> dtoList = savedAnswers.stream()
                    .map(AnswerDTO::new)
                    .collect(Collectors.toList());

            return new ResponseEntity<>(CollectionModel.of(dtoList), HttpStatus.CREATED);

        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<CollectionModel<AnswerDTO>> getAnswersByStudent(@PathVariable UUID studentId) {
        List<AnswerDTO> responsesDTO = answerRepository.findByStudentId(studentId).stream()
                .map(AnswerDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(responsesDTO));
    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<CollectionModel<AnswerDTO>> getAnswersToQuestion(@PathVariable UUID questionId) {
        List<AnswerDTO> responsesDTO = answerRepository.findByQuestionId(questionId).stream()
                .map(AnswerDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(responsesDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnswerDTO> getAnswerById(@PathVariable UUID id) {
        return answerRepository.findById(id)
                .map(AnswerDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnswerDTO> updateAnswer(@PathVariable UUID id, @RequestBody Answer answerDetails) {
        return answerRepository.findById(id)
                .map(answer -> {
                    answer.setContent(answerDetails.getContent());
                    Answer updatedAnswer = answerRepository.save(answer);
                    return ResponseEntity.ok(new AnswerDTO(updatedAnswer));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnswer(@PathVariable UUID id) {
        if (answerRepository.existsById(id)) {
            answerRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}