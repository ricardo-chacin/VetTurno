package com.ricardochacin.vetturno.controller;

import com.ricardochacin.vetturno.dto.VeterinarioDTO;
import com.ricardochacin.vetturno.dto.VeterinarioRequest;
import com.ricardochacin.vetturno.service.VeterinarioService;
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
@RequestMapping("/api/veterinarios")
public class VeterinarioController {

    private final VeterinarioService veterinarioService;

    public VeterinarioController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    @PostMapping
    public ResponseEntity<VeterinarioDTO> crearVeterinario(
            @Valid @RequestBody VeterinarioRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(veterinarioService.crearVeterinario(request));
    }

    @GetMapping
    public ResponseEntity<List<VeterinarioDTO>> listarVeterinarios() {
        return ResponseEntity.ok(veterinarioService.listarVeterinarios());
    }
}
