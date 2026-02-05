package br.com.bassi.safenotes.repository;

import br.com.bassi.safenotes.entity.Role;
import br.com.bassi.safenotes.entity.Scope;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(String name);
}
