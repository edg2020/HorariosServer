package com.example.Controller;

import com.example.Model.Calendario;
import com.example.Repository.CursoRepository;
import com.example.Repository.DiaRepository;
import com.example.dto.CalendarioRangoRequest;
import com.example.dto.CalendarioRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final DiaRepository diaRepository;
    private final CursoRepository cursoRepository;

    public CalendarioController(DiaRepository diaRepository, CursoRepository cursoRepository) {
        this.diaRepository = diaRepository;
        this.cursoRepository = cursoRepository;
    }

    // Insertar un dia en el calendario
    @PostMapping("")
    public ResponseEntity<?> crearDia(@RequestBody CalendarioRequest req) {
        if (req.idCurso() == null || req.fecha() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Faltan datos obligatorios: idCurso y fecha"));
        }

        if (!cursoRepository.existsById(req.idCurso())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "El curso no existe"));
        }

        if (diaRepository.existsByFecha(req.fecha())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", "Esa fecha ya existe en el calendario"));
        }

        // Si no se indica, un dia es lectivo cuando no es sabado ni domingo
        boolean esLectivo = req.esLectivo() != null ? req.esLectivo() : esLaborable(req.fecha());

        Calendario guardado = diaRepository.save(new Calendario(req.idCurso(), req.fecha(), esLectivo));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "El día ha sido creado correctamente", "id", guardado.getId()));
    }

    // Insertar todos los dias de un rango (los que ya existen se saltan)
    @PostMapping("/generar")
    public ResponseEntity<?> generarRango(@RequestBody CalendarioRangoRequest req) {
        if (req.idCurso() == null || req.desde() == null || req.hasta() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Faltan datos obligatorios: idCurso, desde y hasta"));
        }

        if (req.desde().isAfter(req.hasta())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha inicial no puede ser posterior a la fecha final"));
        }

        if (!cursoRepository.existsById(req.idCurso())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "El curso no existe"));
        }

        List<Calendario> nuevos = new ArrayList<>();
        int omitidos = 0;

        for (LocalDate dia = req.desde(); !dia.isAfter(req.hasta()); dia = dia.plusDays(1)) {
            if (diaRepository.existsByFecha(dia)) {
                omitidos++;
                continue;
            }
            nuevos.add(new Calendario(req.idCurso(), dia, esLaborable(dia)));
        }

        diaRepository.saveAll(nuevos);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje", "El rango de fechas ha sido creado correctamente",
                        "creados", nuevos.size(),
                        "omitidos", omitidos
                ));
    }

    private boolean esLaborable(LocalDate fecha) {
        DayOfWeek d = fecha.getDayOfWeek();
        return d != DayOfWeek.SATURDAY && d != DayOfWeek.SUNDAY;
    }

    // Bloquear un dia especifico pasando una fecha por el api path
    @PostMapping("/bloquear/{fecha}")
    public ResponseEntity<?> bloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, false);
    }

    // Desbloquear un dia especifico pasando una fecha por el api path
    @PostMapping("/desbloquear/{fecha}")
    public ResponseEntity<?> desbloquearDia(@PathVariable String fecha) {
        return cambiarEstado(fecha, true);
    }

    // Bloquear un rango de dias pasando fechas como parametros
    @PostMapping("/bloquear")
    public ResponseEntity<?> bloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, false);
    }

    // Desbloquear un rango de dias pasando fechas como parametros
    @PostMapping("/desbloquear")
    public ResponseEntity<?> desbloquearPorRango(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return cambiarEstadoRango(from, to, true);
    }

    private ResponseEntity<?> cambiarEstado(
            String fecha,
            boolean nuevoStatus
    ) {
        LocalDate fechaDate;

        try {
            fechaDate = LocalDate.parse(fecha);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha está mal formateada"));
        }

        Calendario calendario = diaRepository.findByFecha(fechaDate)
                .orElse(null);

        if (calendario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "La fecha no existe"));
        }

        if (calendario.isStatus() == nuevoStatus) {
            return ResponseEntity.ok()
                    .body(Map.of("mensaje", "El estado ya tiene el valor solicitado"));
        }

        diaRepository.cambiarStatusDiaByFecha(
                fechaDate,
                nuevoStatus
        );

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El día ha sido desbloqueado" : "El día ha sido bloqueado"));
    }

    private ResponseEntity<?> cambiarEstadoRango(
            String from,
            String to,
            boolean nuevoStatus
    ) {
        LocalDate fechaFrom;
        LocalDate fechaTo;

        try {
            fechaFrom = LocalDate.parse(from);
            fechaTo = LocalDate.parse(to);

        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Las fechas están mal formateadas"));
        }

        if (fechaFrom.isAfter(fechaTo)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "La fecha inicial no puede ser posterior a la fecha final"));
        }

        diaRepository.cambiarStatusRangoByFechas(
                fechaFrom,
                fechaTo,
                nuevoStatus
        );

        return ResponseEntity.ok()
                .body(Map.of("mensaje", nuevoStatus ? "El rango de fechas ha sido desbloqueado correctamente" : "El rango de fechas ha sido bloqueado correctamente"));
    }
}