/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.EjercicioPractico1.demo.Controllers;

import com.EjercicioPractico1.demo.Domain.Categoria;
import com.EjercicioPractico1.demo.Service.GymService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {
    
    @Autowired
    private GymService gimnasioService;
    
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("categorias", gimnasioService.listarCategorias());
        return "categoria/listado";
    }
    
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria) {
        gimnasioService.guardarCategoria(categoria);
        return "redirect:/categoria/listado";
    }
    
    @GetMapping("/editar/{id}")
public String editar(@PathVariable Integer id, Model model) {
    model.addAttribute("categoria", gimnasioService.obtenerCategoriaPorId(id));
    return "categoria/formulario";
}

@GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Integer id) {
    gimnasioService.eliminarCategoria(id);
    return "redirect:/categoria/listado";
}
}

