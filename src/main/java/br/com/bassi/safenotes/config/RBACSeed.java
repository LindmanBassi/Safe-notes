package br.com.bassi.safenotes.config;

import br.com.bassi.safenotes.entity.Role;
import br.com.bassi.safenotes.entity.Scope;
import br.com.bassi.safenotes.entity.User;
import br.com.bassi.safenotes.repository.RoleRepository;
import br.com.bassi.safenotes.repository.ScopeRepository;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;


@Configuration
@RequiredArgsConstructor

public class RBACSeed implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final ScopeRepository scopeRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // 1. create scope
        var noteRead = ensureScope("note:read");
        var noteWrite = ensureScope("note:write");
        var profileRead = ensureScope("profile:read");

        // 2. create roles
        var roleViewer = ensureRole("VIEWER", Set.of(profileRead));
        var roleUser = ensureRole("USER", Set.of(noteRead,noteWrite,profileRead));

        // 3. create users
        ensureUser("bruno", "senha", roleUser);
        ensureUser("joao", "senha", roleUser);
        ensureUser("ana", "senha", roleViewer);
    }



    private Scope ensureScope(String name){
        return scopeRepository.findByName(name)
                .orElseGet(() -> scopeRepository.save(new Scope(name)));
    }

    private Role ensureRole(String name, Set<Scope> scopes){
        return roleRepository.findByName(name)
                .map(role ->{
                    role.setScopes(scopes);
                    return roleRepository.save(role);
                })
                .orElseGet(() -> roleRepository.save(new Role(name, scopes)));
    }

    private User ensureUser(String username, String password, Role role) {
        var passwordEncoded = bCryptPasswordEncoder.encode(password);
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setPassword(passwordEncoded);
                    user.setRoles(Set.of(role));
                    return userRepository.save(user);
                })
                .orElseGet(() -> userRepository.save(new User(username, passwordEncoded, Set.of(role),1)));
    }
}
