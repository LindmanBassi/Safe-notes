package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.controller.dto.NoteResponse;
import br.com.bassi.safenotes.entity.Note;
import br.com.bassi.safenotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListNoteService {

    private final NoteRepository noteRepository;

    public List<NoteResponse> listNotes(Long userId){
        return noteRepository.findAllByOwnerId(userId)
                .stream()
                .map(NoteResponse::fromEntity)
                .collect(Collectors.toList());
    }
}
