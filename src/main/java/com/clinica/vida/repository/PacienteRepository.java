package com.clinica.vida.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clinica.vida.entity.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}

