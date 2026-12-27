package com.ricardochacin.vetturno.repository;

import com.ricardochacin.vetturno.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository
        extends JpaRepository<Mascota, Long> {
}