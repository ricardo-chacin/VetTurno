package com.ricardochacin.vetturno.service;

import com.ricardochacin.vetturno.dto.VeterinarioDTO;
import com.ricardochacin.vetturno.dto.VeterinarioRequest;
import com.ricardochacin.vetturno.model.Veterinario;
import com.ricardochacin.vetturno.repository.VeterinarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarioService {

    private final VeterinarioRepository veterinarioRepository;

    public VeterinarioService(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    public VeterinarioDTO crearVeterinario(VeterinarioRequest request) {
        Veterinario veterinario = new Veterinario();
        veterinario.setNombre(request.getNombre());
        veterinario.setEspecialidad(request.getEspecialidad());

        return convertirADTO(veterinarioRepository.save(veterinario));
    }

    public List<VeterinarioDTO> listarVeterinarios() {
        return veterinarioRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    private VeterinarioDTO convertirADTO(Veterinario veterinario) {
        VeterinarioDTO dto = new VeterinarioDTO();
        dto.setId(veterinario.getId());
        dto.setNombre(veterinario.getNombre());
        dto.setEspecialidad(veterinario.getEspecialidad());
        return dto;
    }
}
