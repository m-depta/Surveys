package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.SubjectController;
import pl.polsl.take2026.surveys.controller.LecturerController;
import pl.polsl.take2026.surveys.entity.Subject;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class SubjectDTO extends RepresentationModel<SubjectDTO> {

    private final UUID id;
    private final String name;

    public SubjectDTO(Subject subject) {
        super();
        this.id = subject.getId();
        this.name = subject.getName();

        this.add(linkTo(methodOn(SubjectController.class)
                .getSubjectById(subject.getId())).withSelfRel());

        this.add(linkTo(methodOn(SubjectController.class)
                .getAllSubjects()).withRel("all-subjects"));

        if (subject.getLecturer() != null) {
            this.add(linkTo(methodOn(LecturerController.class)
                    .getLecturerById(subject.getLecturer().getId())).withRel("lecturer"));
        }
    }
}