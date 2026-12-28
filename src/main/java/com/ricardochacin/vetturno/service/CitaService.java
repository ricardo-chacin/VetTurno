package com.ricardochacin.vetturno.service;

import com.ricardochacin.vetturno.dto.CitaDTO;
import com.ricardochacin.vetturno.dto.CitaRequest;
import com.ricardochacin.vetturno.dto.MascotaDTO;
import com.ricardochacin.vetturno.dto.PropietarioDTO;
import com.ricardochacin.vetturno.dto.VeterinarioDTO;
import com.ricardochacin.vetturno.model.Cita;
import com.ricardochacin.vetturno.model.Mascota;
import com.ricardochacin.vetturno.model.Propietario;
import com.ricardochacin.vetturno.model.Veterinario;
import com.ricardochacin.vetturno.repository.CitaRepository;
import com.ricardochacin.vetturno.repository.MascotaRepository;
import com.ricardochacin.vetturno.repository.VeterinarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final MascotaRepository mascotaRepository;
    private final VeterinarioRepository veterinarioRepository;

    public CitaService(
            CitaRepository citaRepository,
            MascotaRepository mascotaRepository,
            VeterinarioRepository veterinarioRepository) {
        this.citaRepository = citaRepository;
        this.mascotaRepository = mascotaRepository;
        this.veterinarioRepository = veterinarioRepository;
    }

    public CitaDTO crearCita(CitaRequest request) {
        if (request == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La solicitud de cita es obligatoria");
        }

            if (request.getMotivo() == null ||
                    request.getMotivo().isBlank()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El motivo de la cita es obligatorio"
                );
            }

        LocalDateTime fechaHora = request.getFechaHora();
        if (fechaHora == null || !fechaHora.isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La fecha y hora debe ser futura");
        }

        if (request.getMascotaId() == null || request.getVeterinarioId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Los identificadores de mascota y veterinario son obligatorios");
        }

        Mascota mascota = mascotaRepository.findById(request.getMascotaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Mascota no encontrada: " + request.getMascotaId()));

        Veterinario veterinario = veterinarioRepository.findById(request.getVeterinarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Veterinario no encontrado: " + request.getVeterinarioId()));

        if (citaRepository.existsByVeterinario_IdAndFechaHora(
                veterinario.getId(), fechaHora)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "El veterinario ya tiene una cita en esa fecha y hora");
        }

        Cita cita = new Cita();
        cita.setFechaHora(fechaHora);
        cita.setMotivo(request.getMotivo());
        cita.setMascota(mascota);
        cita.setVeterinario(veterinario);

        return convertirADTO(citaRepository.save(cita));
    }

    public List<CitaDTO> listarCitas() {
        return citaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public List<CitaDTO> listarCitasPorVeterinario(Long veterinarioId) {
        return citaRepository.findByVeterinario_Id(veterinarioId)
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    private CitaDTO convertirADTO(Cita cita) {
        CitaDTO dto = new CitaDTO();
        dto.setId(cita.getId());
        dto.setFechaHora(cita.getFechaHora());
        dto.setMotivo(cita.getMotivo());

        Mascota mascota = cita.getMascota();
        MascotaDTO mascotaDTO = new MascotaDTO();
        mascotaDTO.setId(mascota.getId());
        mascotaDTO.setNombre(mascota.getNombre());
        mascotaDTO.setEspecie(mascota.getEspecie());
        mascotaDTO.setRaza(mascota.getRaza());
        mascotaDTO.setPropietarioId(mascota.getPropietario().getId());
        dto.setMascota(mascotaDTO);

        Propietario propietario = mascota.getPropietario();
        PropietarioDTO propietarioDTO = new PropietarioDTO();
        propietarioDTO.setId(propietario.getId());
        propietarioDTO.setNombre(propietario.getNombre());
        propietarioDTO.setTelefono(propietario.getTelefono());
        propietarioDTO.setEmail(propietario.getEmail());
        dto.setPropietario(propietarioDTO);

        Veterinario veterinario = cita.getVeterinario();
        VeterinarioDTO veterinarioDTO = new VeterinarioDTO();
        veterinarioDTO.setId(veterinario.getId());
        veterinarioDTO.setNombre(veterinario.getNombre());
        veterinarioDTO.setEspecialidad(veterinario.getEspecialidad());
        dto.setVeterinario(veterinarioDTO);

        return dto;
    }
}
