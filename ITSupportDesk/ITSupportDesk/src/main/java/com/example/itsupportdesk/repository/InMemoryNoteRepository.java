package com.example.ITSupportDesk.repository;

import com.example.ITSupportDesk.model.Note;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryNoteRepository implements NoteRepository {

    private final Map<Long, Note> notes =
            new LinkedHashMap<>();

    private long nextId = 1L;

    public InMemoryNoteRepository() {

        save(new Note(null, 1L,
                "Customer reported Wi-Fi issue"));

        save(new Note(null, 1L,
                "Router requires investigation"));

        save(new Note(null, 2L,
                "Software installation requested"));

        save(new Note(null, 3L,
                "Server upgrade under review"));

        save(new Note(null, 4L,
                "Printer requires maintenance"));
    }

    @Override
    public List<Note> findAll() {
        return List.of();
    }

    @Override
    public Optional<Note> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public Note save(Note entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }
}