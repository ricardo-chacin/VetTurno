package com.ricardochacin.vetturno.repository;

import com.ricardochacin.vetturno.model.Propietario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropietarioRepository
        extends JpaRepository<Propietario, Long> {
}