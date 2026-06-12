package pl.polsl.take2026.surveys.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polsl.take2026.surveys.dto.SubjectDTO;
import pl.polsl.take2026.surveys.entity.Subject;
import pl.polsl.take2026.surveys.repository.SubjectRepository;
import pl.polsl.take2026.surveys.repository.LecturerRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectRepository subjectRepository;
    private final LecturerRepository lecturerRepository;

    @GetMapping
    public ResponseEntity<CollectionModel<SubjectDTO>> getAllSubjects() {
        List<SubjectDTO> subjectsDTO = subjectRepository.findAll().stream()
                .map(SubjectDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(subjectsDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubjectDTO> getSubjectById(@PathVariable UUID id) {
        return subjectRepository.findById(id)
                .map(SubjectDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<CollectionModel<SubjectDTO>> searchSubjectsByName(@RequestParam String keyword) {
        List<SubjectDTO> subjectsDTO = subjectRepository.findByNameContainingIgnoreCase(keyword).stream()
                .map(SubjectDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(subjectsDTO));
    }

    @PostMapping
    public ResponseEntity<SubjectDTO> createSubject(@RequestBody Subject subject) {
        Subject savedSubject = subjectRepository.save(subject);
        return new ResponseEntity<>(new SubjectDTO(savedSubject), HttpStatus.CREATED);
    }

    @PutMapping("/{subjectId}/lecturer/{lecturerId}")
    public ResponseEntity<SubjectDTO> assignLecturerToSubject(
            @PathVariable UUID subjectId,
            @PathVariable UUID lecturerId) {

        return subjectRepository.findById(subjectId).flatMap(subject ->
                lecturerRepository.findById(lecturerId).map(lecturer -> {
                    subject.setLecturer(lecturer);
                    Subject updatedSubject = subjectRepository.save(subject);
                    return ResponseEntity.ok(new SubjectDTO(updatedSubject));
                })
        ).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubjectDTO> updateSubject(@PathVariable UUID id, @RequestBody Subject details) {
        return subjectRepository.findById(id)
                .map(subject -> {
                    subject.setName(details.getName());
                    if (details.getLecturer() != null) {
                        subject.setLecturer(details.getLecturer());
                    }
                    Subject updatedSubject = subjectRepository.save(subject);
                    return ResponseEntity.ok(new SubjectDTO(updatedSubject));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubject(@PathVariable UUID id) {
        if (subjectRepository.existsById(id)) {
            subjectRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}