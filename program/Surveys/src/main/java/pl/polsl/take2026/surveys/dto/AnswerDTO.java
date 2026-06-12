package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.AnswerController;
import pl.polsl.take2026.surveys.controller.QuestionController;
import pl.polsl.take2026.surveys.controller.StudentController;
import pl.polsl.take2026.surveys.entity.Answer;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class AnswerDTO extends RepresentationModel<AnswerDTO> {

    private final UUID id;
    private final String content;

    public AnswerDTO(Answer answer) {
        super();
        this.id = answer.getId();
        this.content = answer.getContent();

        if (answer.getStudent() != null) {
            this.add(linkTo(methodOn(AnswerController.class)
                    .getAnswersByStudent(answer.getStudent().getId())).withRel("student-responses"));
        }

        if (answer.getQuestion() != null) {
            this.add(linkTo(methodOn(AnswerController.class)
                    .getAnswersToQuestion(answer.getQuestion().getId())).withRel("question-responses"));
        }

        if (answer.getStudent() != null) {
            this.add(linkTo(methodOn(StudentController.class)
                    .getStudentById(answer.getStudent().getId())).withRel("student"));

            this.add(linkTo(methodOn(AnswerController.class)
                    .getAnswersByStudent(answer.getStudent().getId())).withRel("student-responses"));
        }

        if (answer.getQuestion() != null) {
            this.add(linkTo(methodOn(QuestionController.class)
                    .getQuestionById(answer.getQuestion().getId())).withRel("question"));

            this.add(linkTo(methodOn(AnswerController.class)
                    .getAnswersToQuestion(answer.getQuestion().getId())).withRel("question-responses"));
        }

        this.add(linkTo(methodOn(AnswerController.class)
                .getAllAnswers()).withRel("all-responses"));
    }
}