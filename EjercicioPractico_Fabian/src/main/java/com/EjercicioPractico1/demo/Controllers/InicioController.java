/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.EjercicioPractico1.demo.Controllers;

import com.EjercicioPractico1.demo.Service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @Autowired
    private GymService gimnasioService;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("servicios", gimnasioService.listarServicios());
        return "index";
    }
}
