package pl.polsl.take2026.surveys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.polsl.take2026.surveys.entity.Answer;

import java.util.List;
import java.util.UUID;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, UUID> {
    List<Answer> findByStudentId(UUID studentId);
    List<Answer> findByQuestionId(UUID questionId);
}
