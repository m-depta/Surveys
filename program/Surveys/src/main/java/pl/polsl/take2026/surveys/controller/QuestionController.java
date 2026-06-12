package pl.polsl.take2026.surveys.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polsl.take2026.surveys.dto.QuestionDTO;
import pl.polsl.take2026.surveys.entity.Question;
import pl.polsl.take2026.surveys.repository.QuestionRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionRepository questionRepository;

    @GetMapping
    public ResponseEntity<CollectionModel<QuestionDTO>> getAllQuestions() {
        List<QuestionDTO> questionsDTO = questionRepository.findAll().stream()
                .map(QuestionDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(questionsDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> getQuestionById(@PathVariable UUID id) {
        return questionRepository.findById(id)
                .map(QuestionDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<QuestionDTO> createQuestion(@RequestBody Question question) {
        Question savedQuestion = questionRepository.save(question);
        return new ResponseEntity<>(new QuestionDTO(savedQuestion), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionDTO> updateQuestion(@PathVariable UUID id, @RequestBody Question questionDetails) {
        return questionRepository.findById(id)
                .map(question -> {
                    question.setText(questionDetails.getText());
                    if (questionDetails.getSurvey() != null) {
                        question.setSurvey(questionDetails.getSurvey());
                    }
                    Question updatedQuestion = questionRepository.save(question);
                    return ResponseEntity.ok(new QuestionDTO(updatedQuestion));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable UUID id) {
        if (questionRepository.existsById(id)) {
            questionRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}