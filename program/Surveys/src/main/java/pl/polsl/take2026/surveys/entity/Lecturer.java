package pl.polsl.take2026.surveys.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Lecturers")
@Getter @Setter
public class Lecturer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String firstName;

    private String lastName;

    @OneToMany(mappedBy = "lecturer")
    private List<Subject> subjects;
}