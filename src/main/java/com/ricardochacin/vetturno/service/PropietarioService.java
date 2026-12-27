package com.ricardochacin.vetturno.service;

import com.ricardochacin.vetturno.repository.PropietarioRepository;
import org.springframework.stereotype.Service;
import com.ricardochacin.vetturno.dto.PropietarioRequest;
import com.ricardochacin.vetturno.dto.PropietarioDTO;
import com.ricardochacin.vetturno.model.Propietario;
import java.util.List;

@Service
public class PropietarioService {

    private final PropietarioRepository propietarioRepository;

    public PropietarioService(PropietarioRepository propietarioRepository) {
        this.propietarioRepository = propietarioRepository;
    }

    public PropietarioDTO crearPropietario(PropietarioRequest request) {

        Propietario propietario = new Propietario();

        propietario.setNombre(request.getNombre());
        propietario.setTelefono(request.getTelefono());
        propietario.setEmail(request.getEmail());

        Propietario guardado = propietarioRepository.save(propietario);

        PropietarioDTO dto = new PropietarioDTO();

        dto.setId(guardado.getId());
        dto.setNombre(guardado.getNombre());
        dto.setTelefono(guardado.getTelefono());
        dto.setEmail(guardado.getEmail());

        return dto;
    }

    public List<PropietarioDTO> listarPropietarios() {

        return propietarioRepository.findAll()
                .stream()
                .map(propietario -> {
                    PropietarioDTO dto = new PropietarioDTO();

                    dto.setId(propietario.getId());
                    dto.setNombre(propietario.getNombre());
                    dto.setTelefono(propietario.getTelefono());
                    dto.setEmail(propietario.getEmail());

                    return dto;
                })
                .toList();
    }
}