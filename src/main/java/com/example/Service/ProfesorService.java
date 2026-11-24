package com.example.Service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.example.Model.Profesor;
import com.example.Model.Usuario;
import com.example.Repository.ProfesorRepository;
import com.example.Repository.UsuarioRepository;
import com.example.dto.ProfesorRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProfesorService {

    private final UsuarioRepository usuarioRepository;
    private final ProfesorRepository profesorRepository;

    public ProfesorService(
            UsuarioRepository usuarioRepository,
            ProfesorRepository profesorRepository) {
        this.usuarioRepository = usuarioRepository;
        this.profesorRepository = profesorRepository;
    }

    @Transactional
    public Profesor crearProfesor(ProfesorRequest request) {
        Usuario usuario = new Usuario();

        usuario.setUsername(request.username());
        usuario.setPassword(
                BCrypt.withDefaults().hashToString(12, request.password().toCharArray())
        );
        usuario.setRole("profesor");
        usuario.setStatus(true);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Profesor profesor = new Profesor();

        profesor.setUsuario(usuarioGuardado);
        profesor.setDni(request.dni());
        profesor.setNombre(request.nombre());
        profesor.setApellidos(request.apellidos());
        profesor.setEmail(request.email());
        profesor.setCentro(request.centro());
        profesor.setActivo(true);

        return profesorRepository.save(profesor);
    }
}