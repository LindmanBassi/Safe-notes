package br.com.bassi.safenotes.controller;

import br.com.bassi.safenotes.controller.dto.LoginRequest;
import br.com.bassi.safenotes.controller.dto.LoginResponse;
import br.com.bassi.safenotes.controller.dto.LogoutRequest;
import br.com.bassi.safenotes.controller.dto.RefreshRequest;
import br.com.bassi.safenotes.service.LoginService;
import br.com.bassi.safenotes.service.LogoutService;
import br.com.bassi.safenotes.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final LoginService loginService;
    private final RefreshTokenService refreshTokenService;
    private final LogoutService logoutService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req){

        var response = loginService.login(req.username(),req.password());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> login(@RequestBody RefreshRequest req){

        var response = refreshTokenService.refreshToken(req.refreshToken());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<LoginResponse> logout(@AuthenticationPrincipal Jwt jwt, @RequestBody LogoutRequest req){

        logoutService.logout(Long.parseLong(jwt.getSubject()),req.refreshToken());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/logout-all")
    public ResponseEntity<LoginResponse> logoutAllDevices(@AuthenticationPrincipal Jwt jwt){

        logoutService.logoutAll(Long.parseLong(jwt.getSubject()));
        return ResponseEntity.noContent().build();
    }
}
