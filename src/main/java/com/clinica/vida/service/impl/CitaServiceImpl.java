package com.clinica.vida.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.clinica.vida.entity.Cita;
import com.clinica.vida.repository.CitaRepository;
import com.clinica.vida.service.CitaService;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Override
    public List<Cita> listarTodas() {
        return citaRepository.findAll();
    }

    @Override
    public Cita buscarPorId(Integer id) {
        return citaRepository.findById(id).orElse(null);
    }

    @Override
    public Cita guardar(Cita cita) {
        return citaRepository.save(cita);
    }
}
