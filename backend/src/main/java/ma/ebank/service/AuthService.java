package ma.ebank.service;

import ma.ebank.dto.auth.LoginRequestDTO;
import ma.ebank.dto.auth.TokenResponseDTO;
import ma.ebank.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authManager, JwtService jwtService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public TokenResponseDTO login(LoginRequestDTO dto) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getLogin(), dto.getPassword())
        );

        String token = jwtService.generateToken(dto.getLogin());
        return new TokenResponseDTO(token);
    }
}
