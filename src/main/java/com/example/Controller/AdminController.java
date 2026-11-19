package com.example.Controller;

import com.example.Model.Profesor;
import com.example.Model.Usuario;
import com.example.Repository.ProfesorRepository;

import com.example.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @RequestMapping("/editar")
    public class EditarController {

        @PutMapping("/profesor")
        public ResponseEntity<Profesor> editarProfesor(@RequestBody Profesor profesor) {

            Optional<Profesor> profesorExistente = profesorRepository.findById(profesor.getId());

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
        public ResponseEntity<Usuario> editarUsuario(@RequestBody Usuario usuario) {

            Optional<Usuario> usuarioExistente = usuarioRepository.findById(usuario.getId());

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
