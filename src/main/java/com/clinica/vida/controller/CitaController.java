package com.clinica.vida.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.clinica.vida.entity.Cita;
import com.clinica.vida.service.CitaService;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @GetMapping("/listar")
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "consultaCita";
    }

    @GetMapping("/editar/{id}")
    public String editarCita(@PathVariable Integer id, Model model) {
        Cita cita = citaService.buscarPorId(id);
        model.addAttribute("cita", cita);
        return "mantenimientoCita";
    }

    @PostMapping("/actualizar")
    public String actualizarCita(@ModelAttribute Cita cita, Model model) {
        citaService.guardar(cita);
        model.addAttribute("mensaje", "Cita actualizada con éxito");
        model.addAttribute("citas", citaService.listarTodas());
        return "consultaCita";
    }
}

