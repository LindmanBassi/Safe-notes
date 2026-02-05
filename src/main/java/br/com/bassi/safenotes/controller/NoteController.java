package br.com.bassi.safenotes.controller;

import br.com.bassi.safenotes.controller.dto.CreateNoteRequest;
import br.com.bassi.safenotes.controller.dto.NoteResponse;
import br.com.bassi.safenotes.controller.dto.ReadNoteResponse;
import br.com.bassi.safenotes.controller.dto.UpdateNoteRequest;
import br.com.bassi.safenotes.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.parameters.P;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/notes")
@RequiredArgsConstructor
public class NoteController {

    private final ListNoteService listNoteService;
    private final CrateNoteService crateNoteService;
    private final UpdateNoteService updateNoteService;
    private final DeleteNoteService deleteNoteService;
    private final ReadNoteService readNoteService;

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_note:read')")
    public ResponseEntity<List<NoteResponse>> listNotes(@AuthenticationPrincipal Jwt jwt){
       var notes = listNoteService.listNotes(Long.parseLong(jwt.getSubject()));
       return ResponseEntity.ok(notes);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_note:read')")
    public ResponseEntity<List<NoteResponse>> createNote(@AuthenticationPrincipal Jwt jwt,
                                                         @RequestBody CreateNoteRequest req){

        var resp = crateNoteService.createNote(Long.parseLong(jwt.getSubject()), req.title(),req.content());
        return ResponseEntity.created(URI.create("/notes/" + resp.id())).build();
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_note:read') and @noteAuthz.hasAccess(#id, #jwt)")
    public ResponseEntity <Void> updateNote(@P("jwt") @AuthenticationPrincipal Jwt jwt,
                                                     @P("id") @PathVariable Long id,
                                                         @RequestBody UpdateNoteRequest req){

        updateNoteService.updateNote(id,req);

        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_note:read') and @noteAuthz.hasAccess(#id, #jwt)")
    public ResponseEntity <Void> deleteNote(@P("jwt") @AuthenticationPrincipal Jwt jwt,
                                            @P("id") @PathVariable Long id){

        deleteNoteService.deleteNote(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_note:read') and @noteAuthz.hasAccess(#id, #jwt)")
    public ResponseEntity <ReadNoteResponse> readNote(@P("jwt") @AuthenticationPrincipal Jwt jwt,
                                                      @P("id") @PathVariable Long id){

        var note = readNoteService.readNote(id);

        return ResponseEntity.ok(note);
    }

}
