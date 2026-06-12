package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.LecturerController;
import pl.polsl.take2026.surveys.entity.Lecturer;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class LecturerDTO extends RepresentationModel<LecturerDTO> {

    private final UUID id;
    private final String firstName;
    private final String lastName;

    public LecturerDTO(Lecturer lecturer) {
        super();
        this.id = lecturer.getId();
        this.firstName = lecturer.getFirstName();
        this.lastName = lecturer.getLastName();

        this.add(linkTo(methodOn(LecturerController.class)
                .getLecturerById(lecturer.getId())).withSelfRel());

        this.add(linkTo(methodOn(LecturerController.class)
                .getAllLecturers()).withRel("all-lecturers"));
    }
}