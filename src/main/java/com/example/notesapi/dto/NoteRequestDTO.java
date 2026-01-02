package com.example.notesapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequestDTO {

    @NotBlank
    private String title;

    @NotBlank
    private String content;

}
