package com.example.notesapi.controller;


import com.example.notesapi.dto.NoteRequestDTO;
import com.example.notesapi.dto.NoteResponseDTO;
import com.example.notesapi.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService service;


    @PostMapping
    public NoteResponseDTO create(@Valid @RequestBody NoteRequestDTO request){
        return service.create(request);
    }

    @GetMapping
    public List<NoteResponseDTO> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public NoteResponseDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }


}


