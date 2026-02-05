package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.controller.dto.ProfileResponse;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ProfileResponse readProfile(Jwt jwt) {

        var user = userRepository.getReferenceById(Long.valueOf(jwt.getSubject()));

        return new ProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getTokenVersion(),
                jwt.getClaimAsStringList("scope"),
                jwt.getClaimAsStringList("roles")
        );
    }
}
