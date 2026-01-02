package com.example.notesapi.service.impl;

import com.example.notesapi.dto.NoteRequestDTO;
import com.example.notesapi.dto.NoteResponseDTO;
import com.example.notesapi.entity.Note;
import com.example.notesapi.repository.NoteRepository;
import com.example.notesapi.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository repository;


    @Override
    public NoteResponseDTO create(NoteRequestDTO request) {

        Note note = Note.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        Note saved = repository.save(note);

        return new NoteResponseDTO(saved.getId(),
                saved.getTitle(),
                saved.getContent()
        );
    }

    @Override
    public List<NoteResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(n -> new NoteResponseDTO(
                        n.getId(),
                        n.getTitle(),
                        n.getContent()
                ))
                .toList();
    }

    @Override
    public NoteResponseDTO getById(Long id) {

        Note note = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        return new NoteResponseDTO(
                note.getId(),
                note.getTitle(),
                note.getContent()
        );
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
