package pl.polsl.take2026.surveys.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class AnswerRequestDTO {
    private UUID questionId;
    private String content;
}