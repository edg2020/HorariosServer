package com.example.Controller;

import com.example.Model.Usuario;
import com.example.Repository.UsuarioRepository;
import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController("usuarioController")
@RequestMapping("/api/usuario")
public class UsuarioController {

    private UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        UserSession userSession = UserSessionContext.get();

        Optional<Usuario> user = usuarioRepository.findByUsername(userSession.getUsername());

        if (user.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "status", false,
                    "mensaje", "El usuario no ha sido encontrado"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "status", true,
                "user", user
        ));
    }

}