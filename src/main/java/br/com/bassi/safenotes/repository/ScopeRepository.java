package br.com.bassi.safenotes.repository;

import br.com.bassi.safenotes.entity.Scope;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScopeRepository extends JpaRepository<Scope,Long> {
    Optional <Scope> findByName(String name);
}
