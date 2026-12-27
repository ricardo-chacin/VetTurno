package com.ricardochacin.vetturno.repository;


import com.ricardochacin.vetturno.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository
        extends JpaRepository<Cita, Long> {
}