package com.example.Controller.admin;

import com.example.Model.Horario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController("horarioAdminController")
@RequestMapping("/api/admin/horarios")
public class HorarioController {
<<<<<<< HEAD

    @PersistenceContext
    private EntityManager em;

    // GET /api/admin/horarios/tarde
    @GetMapping("/tarde")
    public List<Map<String, Object>> profesoresTarde() {
        return buscar("TARDE");
    }

    // GET /api/admin/horarios/manana
    @GetMapping("/manana")
    public List<Map<String, Object>> profesoresManana() {
        return buscar("MAÑANA");
    }

    // GET /api/admin/horarios  (todos)
    @GetMapping("")
    public List<Map<String, Object>> todos() {
        return buscar(null);
    }

    private List<Map<String, Object>> buscar(String sesion) {
        List<Horario> horarios = em.createQuery(
                        "select h from Horario h join fetch h.profesor_id", Horario.class)
                .getResultList();

        return horarios.stream()
                .filter(h -> sesion == null || String.valueOf(h.getSesion()).equals(sesion))
                .map(h -> Map.<String, Object>of(
                        "profesorId", h.getProfesor_id().getId(),
                        "nombre", h.getProfesor_id().getNombre(),
                        "apellidos", h.getProfesor_id().getApellidos(),
                        "sesion", String.valueOf(h.getSesion()),
                        "horaInicio", String.valueOf(h.getHora_inicio()),
                        "horaFin", String.valueOf(h.getHora_fin()),
                        "modulo", String.valueOf(h.getModulo())))
                .toList();
    }
=======
>>>>>>> 54c8862 (FIX)
}