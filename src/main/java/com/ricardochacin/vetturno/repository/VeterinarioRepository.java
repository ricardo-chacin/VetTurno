package com.ricardochacin.vetturno.repository;

import com.ricardochacin.vetturno.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeterinarioRepository
        extends JpaRepository<Veterinario, Long> {
}