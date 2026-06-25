/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.EjercicioPractico1.demo.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/contacto")
public class ContactoController {
    
    @GetMapping
    public String mostrarFormulario() {
        return "contacto";
    }
    
    @PostMapping("/enviar")
    public String enviarMensaje(@RequestParam String nombre, 
                                @RequestParam String email, 
                                @RequestParam String mensaje, 
                                Model model) {
        model.addAttribute("nombreEnviado", nombre);
        model.addAttribute("emailEnviado", email);
        return "contacto";
    }
}

