package com.ricardochacin.vetturno.repository;

import com.ricardochacin.vetturno.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    boolean existsByVeterinario_IdAndFechaHora(
            Long veterinarioId,
            LocalDateTime fechaHora
    );

    List<Cita> findByVeterinario_Id(Long veterinarioId);
}