package pl.polsl.take2026.surveys.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polsl.take2026.surveys.dto.LecturerDTO;
import pl.polsl.take2026.surveys.entity.Lecturer;
import pl.polsl.take2026.surveys.repository.LecturerRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/api/lecturers")
@RequiredArgsConstructor
public class LecturerController {

    private final LecturerRepository lecturerRepository;

    @GetMapping
    public ResponseEntity<CollectionModel<LecturerDTO>> getAllLecturers() {
        List<LecturerDTO> lecturersDTO = StreamSupport
                .stream(lecturerRepository.findAll().spliterator(), false)
                .map(LecturerDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(lecturersDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LecturerDTO> getLecturerById(@PathVariable UUID id) {
        return lecturerRepository.findById(id)
                .map(LecturerDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<CollectionModel<LecturerDTO>> searchLecturersByLastName(@RequestParam String lastName) {
        List<LecturerDTO> lecturersDTO = lecturerRepository.findByLastNameIgnoreCase(lastName).stream()
                .map(LecturerDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(CollectionModel.of(lecturersDTO));
    }

    @PostMapping
    public ResponseEntity<LecturerDTO> createLecturer(@RequestBody Lecturer lecturer) {
        Lecturer savedLecturer = lecturerRepository.save(lecturer);
        return new ResponseEntity<>(new LecturerDTO(savedLecturer), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LecturerDTO> updateLecturer(@PathVariable UUID id, @RequestBody Lecturer lecturerDetails) {
        return lecturerRepository.findById(id)
                .map(lecturer -> {
                    lecturer.setFirstName(lecturerDetails.getFirstName());
                    lecturer.setLastName(lecturerDetails.getLastName());
                    Lecturer updatedLecturer = lecturerRepository.save(lecturer);
                    return ResponseEntity.ok(new LecturerDTO(updatedLecturer));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLecturer(@PathVariable UUID id) {
        if (lecturerRepository.existsById(id)) {
            lecturerRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}