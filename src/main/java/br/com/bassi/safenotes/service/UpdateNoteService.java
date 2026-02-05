package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.controller.dto.UpdateNoteRequest;
import br.com.bassi.safenotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateNoteService {
    private final NoteRepository noteRepository;

    @Transactional
    public void updateNote(Long noteId, UpdateNoteRequest req) {

       var note = noteRepository.getReferenceById(noteId);

       note.setTitle(req.title());
       note.setContent(req.content());

       noteRepository.save(note);
    }
}
