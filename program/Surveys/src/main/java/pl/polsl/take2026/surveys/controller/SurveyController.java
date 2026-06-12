package pl.polsl.take2026.surveys.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polsl.take2026.surveys.dto.SurveyDTO;
import pl.polsl.take2026.surveys.dto.QuestionDTO;
import pl.polsl.take2026.surveys.entity.Survey;
import pl.polsl.take2026.surveys.entity.Question;
import pl.polsl.take2026.surveys.repository.SurveyRepository;
import pl.polsl.take2026.surveys.repository.QuestionRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/surveys")
@RequiredArgsConstructor
public class SurveyController {

    private final SurveyRepository surveyRepository;
    private final QuestionRepository questionRepository;

    @GetMapping
    public ResponseEntity<CollectionModel<SurveyDTO>> getAllSurveys() {
        List<SurveyDTO> surveysDTO = surveyRepository.findAll().stream()
                .map(SurveyDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(surveysDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SurveyDTO> getSurveyById(@PathVariable UUID id) {
        return surveyRepository.findById(id)
                .map(SurveyDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SurveyDTO> createSurvey(@RequestBody Survey survey) {
        Survey savedSurvey = surveyRepository.save(survey);
        return new ResponseEntity<>(new SurveyDTO(savedSurvey), HttpStatus.CREATED);
    }

    @PostMapping("/{surveyId}/questions")
    public ResponseEntity<QuestionDTO> addQuestionToSurvey(@PathVariable UUID surveyId, @RequestBody Question question) {
        return surveyRepository.findById(surveyId).map(survey -> {
            question.setSurvey(survey);
            Question savedQuestion = questionRepository.save(question);
            return new ResponseEntity<>(new QuestionDTO(savedQuestion), HttpStatus.CREATED);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{surveyId}/questions/bulk")
    public ResponseEntity<CollectionModel<QuestionDTO>> addMultipleQuestionsToSurvey(
            @PathVariable UUID surveyId,
            @RequestBody List<Question> questions) {

        return surveyRepository.findById(surveyId).map(survey -> {
            questions.forEach(question -> question.setSurvey(survey));

            List<Question> savedQuestions = questionRepository.saveAll(questions);

            List<QuestionDTO> questionsDTO = savedQuestions.stream()
                    .map(QuestionDTO::new)
                    .collect(Collectors.toList());

            return new ResponseEntity<>(CollectionModel.of(questionsDTO), HttpStatus.CREATED);

        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{surveyId}/questions")
    public ResponseEntity<CollectionModel<QuestionDTO>> getQuestionsFromSurvey(@PathVariable UUID surveyId) {
        if (!surveyRepository.existsById(surveyId)) {
            return ResponseEntity.notFound().build();
        }

        return surveyRepository.findById(surveyId)
                .map(survey -> {
                    List<QuestionDTO> questionsDTO = survey.getQuestions().stream()
                            .map(QuestionDTO::new)
                            .collect(Collectors.toList());
                    return ResponseEntity.ok(CollectionModel.of(questionsDTO));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SurveyDTO> updateSurvey(@PathVariable UUID id, @RequestBody Survey surveyDetails) {
        return surveyRepository.findById(id)
                .map(survey -> {
                    survey.setName(surveyDetails.getName());

                    Survey updatedSurvey = surveyRepository.save(survey);
                    return ResponseEntity.ok(new SurveyDTO(updatedSurvey));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSurvey(@PathVariable UUID id) {
        if (surveyRepository.existsById(id)) {
            surveyRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}