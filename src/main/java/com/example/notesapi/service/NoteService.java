package com.example.notesapi.service;

import com.example.notesapi.dto.NoteRequestDTO;
import com.example.notesapi.dto.NoteResponseDTO;

import java.util.List;

public interface NoteService {

    NoteResponseDTO create(NoteRequestDTO request);

    List<NoteResponseDTO> getAll();

    NoteResponseDTO getById(Long id);

    void delete(Long id);

}
