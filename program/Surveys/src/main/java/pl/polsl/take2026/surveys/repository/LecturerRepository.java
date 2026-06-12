package pl.polsl.take2026.surveys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.polsl.take2026.surveys.entity.Lecturer;

import java.util.List;
import java.util.UUID;

@Repository
public interface LecturerRepository extends JpaRepository<Lecturer, UUID> {
    List<Lecturer> findByLastNameIgnoreCase(String lastName);
}