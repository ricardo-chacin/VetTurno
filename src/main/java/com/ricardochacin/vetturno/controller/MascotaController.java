package com.ricardochacin.vetturno.controller;

import com.ricardochacin.vetturno.dto.MascotaDTO;
import com.ricardochacin.vetturno.dto.MascotaRequest;
import com.ricardochacin.vetturno.service.MascotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @PostMapping
    public ResponseEntity<MascotaDTO> crearMascota(
            @Valid @RequestBody MascotaRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mascotaService.crearMascota(request));
    }

    @GetMapping
    public ResponseEntity<List<MascotaDTO>> listarMascotas() {
        return ResponseEntity.ok(mascotaService.listarMascotas());
    }
}
