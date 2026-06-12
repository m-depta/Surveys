package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import pl.polsl.take2026.surveys.controller.StudentController;
import pl.polsl.take2026.surveys.entity.Student;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Getter
public class StudentDTO extends RepresentationModel<StudentDTO> {

    private final UUID id;
    private final String firstName;
    private final String lastName;

    public StudentDTO(Student student) {
        super();
        this.id = student.getId();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();

        this.add(linkTo(methodOn(StudentController.class)
                .getStudentById(student.getId())).withSelfRel());

        this.add(linkTo(methodOn(StudentController.class)
                .getAllStudents()).withRel("all-students"));
    }
}