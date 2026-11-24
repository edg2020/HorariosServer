package com.example.Controller.admin;

import com.example.Model.Solicitud;
import com.example.Repository.SolicitudRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("solicitudAdminController")
@RequestMapping("/api/admin/solicitudes")
public class SolicitudController {

    private SolicitudRepository solicitudRepository;

    public SolicitudController(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @GetMapping("")
    public List<Solicitud> getSolicitudes() { return solicitudRepository.findAll(); }
}