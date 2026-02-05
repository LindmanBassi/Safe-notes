package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteNoteService {

    private final NoteRepository noteRepository;

    public void deleteNote(Long noteId){

        noteRepository.deleteById(noteId);
    }
}
