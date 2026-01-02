package com.example.notesapi.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NoteResponseDTO {

    private Long id;
    private String title;
    private String content;

}
