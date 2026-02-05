package br.com.bassi.safenotes.config;

import br.com.bassi.safenotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component("noteAuthz")
@RequiredArgsConstructor
public class NoteAuthz {

    private final NoteRepository noteRepository;

    @Transactional(readOnly = true)
    public boolean hasAccess(Long noteId, Jwt jwt){

        var userId = Long.valueOf(jwt.getSubject());
        return noteRepository.existsByIdAndOwnerId(noteId,userId);
    }
}
