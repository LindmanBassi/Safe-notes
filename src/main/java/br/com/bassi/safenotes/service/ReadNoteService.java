package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.controller.dto.ReadNoteResponse;
import br.com.bassi.safenotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReadNoteService {

    private final NoteRepository noteRepository;

    public ReadNoteResponse readNote(Long noteId){

      var note =  noteRepository.getReferenceById(noteId);

        return ReadNoteResponse.fromEntity(note);
    }
}
