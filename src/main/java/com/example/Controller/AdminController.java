
package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Model.Usuario;
import com.example.Repository.ProfesorRepository;
import com.example.Repository.UsuarioRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private ProfesorRepository profesorRepository;
    private UsuarioRepository usuarioRepository;

    public AdminController(
            ProfesorRepository profesorRepository,
            UsuarioRepository usuarioRepository) {
        this.profesorRepository = profesorRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @RequestMapping("/usuario")
    public class UsuarioController {

        @GetMapping("")
        public List<Usuario> getUsuarios() {
            return usuarioRepository.findAll();
        }

        @PostMapping("/crear")
        public ResponseEntity<?> crearUsuario(@RequestBody CrearUsuarioRequest usuarioReuest) {
            return ResponseEntity.ok(Map.of("mensaje", "Usuario creado correctamente"));
        }
    }

    @RequestMapping("/editar")
    public class EditarController {

        @PutMapping("/profesor")
        public ResponseEntity<Profesor> editarProfesor(
                @RequestBody Profesor profesor) {

            Optional<Profesor> profesorExistente =
                    profesorRepository.findById(profesor.getId());

            if (profesorExistente.isPresent()) {

                Profesor profesorActualizado = profesorExistente.get();

                profesorActualizado.setDni(profesor.getDni());
                profesorActualizado.setNombre(profesor.getNombre());
                profesorActualizado.setApellidos(profesor.getApellidos());
                profesorActualizado.setEmail(profesor.getEmail());
                profesorActualizado.setActivo(profesor.isActivo());
                profesorActualizado.setCentro(profesor.getCentro());

                profesorRepository.save(profesorActualizado);

                return ResponseEntity.ok(profesorActualizado);
            }

            return ResponseEntity.notFound().build();
        }

        @PutMapping("/usuario")
        public ResponseEntity<Usuario> editarUsuario(
                @RequestBody Usuario usuario) {

            Optional<Usuario> usuarioExistente =
                    usuarioRepository.findById(usuario.getId());

            if (usuarioExistente.isPresent()) {

                Usuario usuarioActualizado = usuarioExistente.get();

                usuarioActualizado.setRole(usuario.getRole());
                usuarioActualizado.setPassword(usuario.getPassword());
                usuarioActualizado.setStatus(usuario.isStatus());

                usuarioRepository.save(usuarioActualizado);

                return ResponseEntity.ok(usuarioActualizado);
            }

            return ResponseEntity.notFound().build();
        }
    }
}