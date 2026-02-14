package com.clinica.vida.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clinica.vida.entity.Cita;

public interface CitaRepository extends JpaRepository<Cita, Integer> {
}

