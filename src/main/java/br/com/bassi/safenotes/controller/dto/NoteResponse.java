package br.com.bassi.safenotes.controller.dto;

import br.com.bassi.safenotes.entity.Note;

public record NoteResponse(Long id, String title) {
    public static NoteResponse fromEntity(Note note) {
        return new NoteResponse(note.getId(), note.getTitle());
    }
}
