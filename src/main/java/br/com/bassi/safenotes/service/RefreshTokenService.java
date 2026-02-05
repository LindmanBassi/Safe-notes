package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.config.JwtConfig;
import br.com.bassi.safenotes.config.OpacToken;
import br.com.bassi.safenotes.controller.dto.LoginResponse;
import br.com.bassi.safenotes.entity.RefreshToken;
import br.com.bassi.safenotes.entity.User;
import br.com.bassi.safenotes.repository.RefreshTokenRepository;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private static final Logger logger = LoggerFactory.getLogger(RefreshTokenService.class);

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtConfig jwtConfig;
    private final AccessTokenService accessTokenService;
    private final UserRepository userRepository;

    @Transactional
    public LoginResponse refreshToken(String opaqueToken) {

        // 1. validar se o opaque token existe
        var opaqueHash =  OpacToken.generateOpaqueHash(opaqueToken);

        var refreshToken = getRefreshToken(opaqueHash);

        // 2. validar se ele esta expirado (jogar excessao)
        if(isExpired(opaqueHash)){
            throw new RuntimeException("Refresh token expired");
        }

        // 3. validar se o refresh token ja foi utilizado (revogar todos os tokens da familia)
        if(refreshToken.getRevokedAt() !=null) {
            logger.warn("Refresh token already revoked - security issue - revoking token family....");
            revokeTokenFamily(refreshToken.getFamilyId());
            throw new RuntimeException("Refresh token already revoked");
        }

        // --- refresh esta valido

        // 4. marcar ele como revogado
        revokedCurrentRefreshToken(refreshToken);

        // 5. emitir um novo access token
        var user = userRepository.getReferenceById(refreshToken.getUser().getId());
        var accessToken = accessTokenService.generateAccessToken(user,refreshToken.getFamilyId());

        // 6. emitir um novo refresh token
        var newRefreshToken = this.generateRefreshToken(user,refreshToken.getFamilyId());

        // 7. retornar os dados do login response
        return new LoginResponse(
                accessToken.getTokenValue(),
                jwtConfig.getExpiresIn(),
                newRefreshToken,
                jwtConfig.getRefreshExpiresIn(),
                accessToken.getClaimAsStringList("scope")
        );

    }

    private void revokedCurrentRefreshToken(RefreshToken refreshToken) {
       var rowsUpdated = refreshTokenRepository.revokeIfNotRevoked(Instant.now(),refreshToken.getOpaqueHash());
       if (rowsUpdated == 0){
           logger.warn("RaceCondition: Refresh token already revoked - security issue - revoking token family....");
           revokeTokenFamily(refreshToken.getFamilyId());
           throw new RuntimeException("Refresh token already revoked");
       }
    }

    private void revokeTokenFamily(UUID familyId) {
        refreshTokenRepository.updateRevokedAtByFamilyId(Instant.now(),familyId);
    }

    private RefreshToken getRefreshToken(String opaqueHash) {
        return refreshTokenRepository.findByOpaqueHash(opaqueHash)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    }

    private boolean isExpired(String opaqueHash) {
        return Instant.now().isAfter(refreshTokenRepository.findByOpaqueHash(opaqueHash).get().getExpiresAt());
    }

    @Transactional
    public String generateRefreshToken(User user, UUID familyId){

        var opaqueToken = OpacToken.generate();
        var opaqueHash = OpacToken.generateOpaqueHash(opaqueToken);


        refreshTokenRepository.save(
                new RefreshToken(
                        familyId,
                        opaqueHash,
                        user,
                        Instant.now(),
                        Instant.now().plusSeconds(jwtConfig.getRefreshExpiresIn()))
                );

        return opaqueToken;
    }


}
