package com.example.Controller.admin;

import com.example.Model.Usuario;
import com.example.Repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController("usuariosAdminController")
@RequestMapping("/api/admin/usuarios")
public class UsuarioController {

    private UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("")
    public List<Usuario> getUsuarios() { return usuarioRepository.findAll(); }

    @PostMapping("/crear")
    public ResponseEntity<?> crearUsuario(@RequestBody Usuario usuario) {
        usuarioRepository.save(usuario);
        return ResponseEntity.ok(Map.of("mensaje", "Usuario creado correctamente"));
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editarUsuario(@RequestBody Usuario usuario) {
        Usuario _usuario = usuarioRepository.findById(usuario.getId())
                .orElse(null);

        if (_usuario == null) {
            return ResponseEntity.notFound().build();
        }

        _usuario.setRole(usuario.getRole());
        _usuario.setStatus(usuario.isStatus());

        usuarioRepository.save(_usuario);

        return ResponseEntity.ok(
                Map.of("mensaje", "Usuario editado correctamente")
        );
    }
}
