package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.SurveyController;
import pl.polsl.take2026.surveys.entity.Question;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class QuestionDTO extends RepresentationModel<QuestionDTO> {

    private final UUID id;
    private final String text;

    public QuestionDTO(Question question) {
        super();
        this.id = question.getId();
        this.text = question.getText();

        if (question.getSurvey() != null) {
            this.add(linkTo(methodOn(SurveyController.class)
                    .getSurveyById(question.getSurvey().getId())).withRel("survey"));

            this.add(linkTo(methodOn(SurveyController.class)
                    .getQuestionsFromSurvey(question.getSurvey().getId())).withRel("survey-questions"));
        }
    }
}