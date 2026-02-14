package com.clinica.vida.service;

import java.util.List;
import com.clinica.vida.entity.Cita;

public interface CitaService {
    List<Cita> listarTodas();
    Cita buscarPorId(Integer id);
    Cita guardar(Cita cita);
}
