package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.controller.dto.NoteResponse;
import br.com.bassi.safenotes.entity.Note;
import br.com.bassi.safenotes.repository.NoteRepository;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CrateNoteService {

    private final UserRepository userRepository;
    private final NoteRepository noteRepository;

    public NoteResponse createNote(Long userId, String title, String content) {

        var user=  userRepository.getReferenceById(userId);

        var note = new Note(title,content,user);

        noteRepository.save(note);

        return NoteResponse.fromEntity(note);
    }
}
