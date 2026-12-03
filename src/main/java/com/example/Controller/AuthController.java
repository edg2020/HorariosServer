package com.example.Controller;

import com.example.Model.Usuario;
import com.example.Repository.AuthRepository;
import com.example.Service.JwtService;
import com.example.dto.AuthRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import at.favre.lib.crypto.bcrypt.BCrypt;
import com.example.Model.UserRole;

import java.util.Map;

@RestController("authController")
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthRepository authRepository;

    @Autowired
    private JwtService jwtService;

    public AuthController(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(HttpServletResponse response, @RequestBody AuthRequest authRequest) {

        if (authRequest.getUsername() == null || authRequest.getPassword() == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        String username = authRequest.getUsername();
        String password = authRequest.getPassword();

        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Falta el usuario o la contraseña"
                    ));
        }

        Usuario user = authRepository
                .findByUsername(username)
                .orElse(null);

        if (user == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "El usuario no existe"
                    ));
        }

        BCrypt.Result result = BCrypt.verifyer()
                .verify(password.toCharArray(), user.getPassword());

        if (!result.verified) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "status", false,
                            "mensaje", "Credenciales incorrectas"
                    ));
        }

        Long user_id = user.getId();
        String user_username = user.getUsername();
        UserRole user_role = user.getRole();

        // Generando el JWT token con algunos datos como id,username,role
        String token = jwtService.generateToken(
                user_id,
                user_username,
                user_role.name()
        );

        return ResponseEntity.ok(Map.of(
                "status", true,
                "mensaje", "Inicio de sesión correcto",
                "token", token
        ));
    }
}
