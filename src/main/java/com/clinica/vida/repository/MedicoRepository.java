package com.clinica.vida.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clinica.vida.entity.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Integer> {
}
