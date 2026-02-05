package br.com.bassi.safenotes.service;

import br.com.bassi.safenotes.config.JwtConfig;
import br.com.bassi.safenotes.controller.dto.LoginResponse;
import br.com.bassi.safenotes.entity.User;
import br.com.bassi.safenotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RefreshTokenService refreshTokenService;
    private final AccessTokenService accessTokenService;
    private final JwtConfig jwtConfig;

    @Transactional
    public LoginResponse login(String username, String password) {

        // 1. validar usuario
        var user = extracted(username, password);

        // 2. gerar a familia do token
        var familyId = UUID.randomUUID();

        // 3. emitir o refresh do token
        var opaqueToken = refreshTokenService.generateRefreshToken(user,familyId);

        // 4. emitir o access token
        var accessToken = accessTokenService.generateAccessToken(user,familyId);

        // 5. retornar os dados de login response
        return new LoginResponse(
                accessToken.getTokenValue(),
                jwtConfig.getExpiresIn(),
                opaqueToken,
                jwtConfig.getRefreshExpiresIn(),
                accessToken.getClaimAsStringList("scope")
        );
    }

    private User extracted(String username, String password) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(RuntimeException::new);

        var isPasswordValid = bCryptPasswordEncoder.matches(password, user.getPassword());
        if (!isPasswordValid){
            throw new RuntimeException("Invalid Password");
        }
        return user;
    }
}
