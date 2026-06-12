package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.SubjectController;
import pl.polsl.take2026.surveys.controller.SurveyController;
import pl.polsl.take2026.surveys.entity.Survey;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class SurveyDTO extends RepresentationModel<SurveyDTO> {

    private final UUID id;
    private final String name;

    public SurveyDTO(Survey survey) {
        super();
        this.id = survey.getId();
        this.name = survey.getName();

        if (survey.getSubject() != null) {
            this.add(linkTo(methodOn(SubjectController.class)
                    .getSubjectById(survey.getSubject().getId())).withRel("subject"));
        }

        this.add(linkTo(methodOn(SurveyController.class)
                .getSurveyById(survey.getId())).withSelfRel());

        this.add(linkTo(methodOn(SurveyController.class)
                .getAllSurveys()).withRel("all-surveys"));

        this.add(linkTo(methodOn(SurveyController.class)
                .getQuestionsFromSurvey(survey.getId())).withRel("questions"));
    }
}