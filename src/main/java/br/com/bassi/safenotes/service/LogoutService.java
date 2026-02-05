package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.config.OpacToken;
import br.com.bassi.safenotes.repository.RefreshTokenRepository;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.security.oauth2.server.resource.autoconfigure.OAuth2ResourceServerProperties;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class LogoutService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    public void logout(Long userId, String opaqueToken) {

        var opaqueHash = OpacToken.generateOpaqueHash(opaqueToken);

       var isRefreshFromUser = refreshTokenRepository.existsByOpaqueHashAndUserId(opaqueHash, userId);

       if(!isRefreshFromUser){
           throw new RuntimeException("Invalid refresh token");
       }


       refreshTokenRepository.revokeIfNotRevoked(Instant.now(), opaqueHash);
    }

    @Transactional
    public void logoutAll(long userId) {

        userRepository.incrementTokenVersion(userId);
        refreshTokenRepository.revokeAllFromUserId(Instant.now(),userId);
    }
}
