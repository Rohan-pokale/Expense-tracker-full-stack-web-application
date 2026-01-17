package com.expensetracker.expensetracker.Security;


import com.expensetracker.expensetracker.dto.AuthResponse;
import com.expensetracker.expensetracker.dto.LoginRequest;
import com.expensetracker.expensetracker.dto.SignupRequest;
import com.expensetracker.expensetracker.entity.Role;
import com.expensetracker.expensetracker.entity.Token;
import com.expensetracker.expensetracker.entity.User;
import com.expensetracker.expensetracker.repository.RoleRepository;
import com.expensetracker.expensetracker.repository.TokenRepository;
import com.expensetracker.expensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final TokenRepository tokenRepo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public void signup(SignupRequest req) {
         Role role = roleRepo.findByName("ROLE_USER")
                .orElseThrow();

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.getRoles().add(role);

        userRepo.save(user);
    }

    public AuthResponse login(LoginRequest req) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
        );

        User user = userRepo.findByEmail(req.getEmail()).orElseThrow();

        // 🔥 Allow only 2 active tokens
        List<Token> activeTokens = tokenRepo.findByUserAndRevokedFalseOrderByCreatedAtAsc(user);

        if (activeTokens.size() >= 2) {
            Token oldest = activeTokens.get(0);
            oldest.setRevoked(true);
            tokenRepo.save(oldest);
        }

        String jwt = jwtService.generateToken(user);

        Token token = new Token();
        token.setToken(jwt);
        token.setUser(user);
        token.setCreatedAt(LocalDateTime.now());
        token.setRevoked(false);

        tokenRepo.save(token);

        return new AuthResponse(jwt);
    }

    public void logout(String jwt) {
        Token token = tokenRepo.findAll().stream()
                .filter(t -> t.getToken().equals(jwt))
                .findFirst()
                .orElseThrow();

        token.setRevoked(true);
        tokenRepo.save(token);
    }
}

