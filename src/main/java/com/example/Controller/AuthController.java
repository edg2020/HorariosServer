package com.example.Controller;

import com.example.Model.Usuario;
import com.example.Repository.AuthRepository;
import com.example.dto.AuthRequest;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import at.favre.lib.crypto.bcrypt.BCrypt;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthRepository authRepository;

    public AuthController(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(HttpServletResponse response, @RequestBody AuthRequest authRequest) {
        if (authRequest.getUsername() == null || authRequest.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        String username = authRequest.getUsername();
        String password = authRequest.getPassword();

        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        Usuario user = authRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "El usuario no existe"
                    ));
        }

        // Verificar la contraseña con bcrypt
        BCrypt.Result result = BCrypt.verifyer()
                .verify(password.toCharArray(), user.getPassword());

        if (!result.verified) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Credenciales incorrectas"
                    ));
        }

        // Pasarle la cookie al cliente
        Cookie cookie_username = new Cookie("username", user.getUsername().toString());
        Cookie cookie_role = new Cookie("user_role", user.getRole().toString());

        cookie_username.setMaxAge(0);
        cookie_username.setPath("/");

        cookie_role.setMaxAge(0);
        cookie_role.setPath("/");

        response.addCookie(cookie_username);
        response.addCookie(cookie_role);

        return ResponseEntity.ok(Map.of(
                "status", true,
                "mensaje", "Inicio de sesión correcto"
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest authRequest) {
        if (authRequest.getUsername() == null || authRequest.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        String username = authRequest.getUsername();
        String password = authRequest.getPassword();

        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        boolean userExists = authRepository
                .existsByUsername(username);

        if (userExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "El usuario ya existe"
                    ));
        }

        String hash = BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());

        Usuario user = new Usuario(username, hash);
        authRepository.save(user);

        return ResponseEntity.ok(Map.of(
                "status", false,
                "mensaje", "El usuario ha sido registrado correctamente"
        ));
    }
}
