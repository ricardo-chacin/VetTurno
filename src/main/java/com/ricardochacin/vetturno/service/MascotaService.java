package com.ricardochacin.vetturno.service;

import com.ricardochacin.vetturno.dto.MascotaDTO;
import com.ricardochacin.vetturno.dto.MascotaRequest;
import com.ricardochacin.vetturno.model.Mascota;
import com.ricardochacin.vetturno.model.Propietario;
import com.ricardochacin.vetturno.repository.MascotaRepository;
import com.ricardochacin.vetturno.repository.PropietarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final PropietarioRepository propietarioRepository;

    public MascotaService(
            MascotaRepository mascotaRepository,
            PropietarioRepository propietarioRepository) {
        this.mascotaRepository = mascotaRepository;
        this.propietarioRepository = propietarioRepository;
    }

    public MascotaDTO crearMascota(MascotaRequest request) {
        Propietario propietario = propietarioRepository.findById(request.getPropietarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Propietario no encontrado: " + request.getPropietarioId()));

        Mascota mascota = new Mascota();
        mascota.setNombre(request.getNombre());
        mascota.setEspecie(request.getEspecie());
        mascota.setRaza(request.getRaza());
        mascota.setPropietario(propietario);

        return convertirADTO(mascotaRepository.save(mascota));
    }

    public List<MascotaDTO> listarMascotas() {
        return mascotaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    private MascotaDTO convertirADTO(Mascota mascota) {
        MascotaDTO dto = new MascotaDTO();
        dto.setId(mascota.getId());
        dto.setNombre(mascota.getNombre());
        dto.setEspecie(mascota.getEspecie());
        dto.setRaza(mascota.getRaza());
        dto.setPropietarioId(mascota.getPropietario().getId());
        return dto;
    }
}
