package com.ricardochacin.vetturno.controller;

import com.ricardochacin.vetturno.service.PropietarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ricardochacin.vetturno.dto.PropietarioRequest;
import com.ricardochacin.vetturno.dto.PropietarioDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/propietarios")
public class PropietarioController {

    private final PropietarioService propietarioService;

    public PropietarioController(PropietarioService propietarioService) {
        this.propietarioService = propietarioService;
    }

    @PostMapping
    public ResponseEntity<PropietarioDTO> crearPropietario(
            @Valid @RequestBody PropietarioRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propietarioService.crearPropietario(request));
    }

    @GetMapping
    public ResponseEntity<List<PropietarioDTO>> listarPropietarios() {
        return ResponseEntity.ok(propietarioService.listarPropietarios());
    }
}