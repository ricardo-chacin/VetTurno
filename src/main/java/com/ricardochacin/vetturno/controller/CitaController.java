package com.ricardochacin.vetturno.controller;

import com.ricardochacin.vetturno.dto.CitaDTO;
import com.ricardochacin.vetturno.dto.CitaRequest;
import com.ricardochacin.vetturno.service.CitaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping
    public ResponseEntity<CitaDTO> crearCita(
            @Valid @RequestBody CitaRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(citaService.crearCita(request));
    }

    @GetMapping
    public ResponseEntity<List<CitaDTO>> listarCitas() {
        return ResponseEntity.ok(citaService.listarCitas());
    }

    @GetMapping("/veterinario/{veterinarioId}")
    public ResponseEntity<List<CitaDTO>> listarCitasPorVeterinario(
            @PathVariable Long veterinarioId) {
        return ResponseEntity.ok(citaService.listarCitasPorVeterinario(veterinarioId));
    }
}
