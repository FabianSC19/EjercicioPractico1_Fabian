/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.EjercicioPractico1.demo.Controllers;

import com.EjercicioPractico1.demo.Domain.Servicio;
import com.EjercicioPractico1.demo.Service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    @Autowired
    private GymService gimnasioService;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("servicios", gimnasioService.listarServicios());
        model.addAttribute("categorias", gimnasioService.listarCategorias());
        return "servicio/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("categorias", gimnasioService.listarCategorias());
        return "servicio/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Servicio servicio) {
        gimnasioService.guardarServicio(servicio);
        return "redirect:/servicio/listado";
    }
}

