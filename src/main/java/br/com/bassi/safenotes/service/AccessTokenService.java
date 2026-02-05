package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.config.JwtConfig;
import br.com.bassi.safenotes.entity.Role;
import br.com.bassi.safenotes.entity.Scope;
import br.com.bassi.safenotes.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccessTokenService {
    private final JwtConfig jwtConfig;
    private final JwtEncoder jwtEncoder;

    public Jwt generateAccessToken(User user, UUID familyId){

        // 1. recuperar roles
        var roles = getCollect(user);

        // 2. recuperar scopes
        var scopes = getScopes(user);
        var tokenVersion = user.getTokenVersion();

        // 3. emitir o jwt
       var claims = JwtClaimsSet.builder()
                .id(UUID.randomUUID().toString())
                .subject(user.getId().toString())
                .issuer(jwtConfig.getIssuer())
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(jwtConfig.getExpiresIn()))
                .claim("username",user.getUsername())
                .claim("family_id", familyId.toString())
                .claim("version", tokenVersion)
                .claim("roles", roles)
                .claim("scope",scopes)
                .build();
       return jwtEncoder.encode(JwtEncoderParameters.from(claims));
    }

    private Set<String> getScopes(User user) {
        Set<Scope> mergedScopes = user.getRoles()
                .stream()
                .map(Role::getScopes)
                .flatMap(Collection::stream)
                .collect(Collectors.toCollection(HashSet::new));
        mergedScopes.addAll(user.getScopes());
        return mergedScopes.stream()
                .map(Scope::getName)
                .collect(Collectors.toSet());
    }

    private Set<String> getCollect(User user) {
        return user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
    }
}
