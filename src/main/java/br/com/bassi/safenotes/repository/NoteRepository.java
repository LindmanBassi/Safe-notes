package br.com.bassi.safenotes.repository;

import br.com.bassi.safenotes.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note,Long> {

    List<Note> findAllByOwnerId(Long userId);

    boolean existsByIdAndOwnerId(Long noteId, Long ownerId);
}
