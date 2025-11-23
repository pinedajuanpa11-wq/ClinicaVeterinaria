package com.example.demo.controller;


import com.example.demo.model.Propietario;
import com.example.demo.repository.PropietarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/propietario")
public class PropietarioController
{
    @Autowired
    private PropietarioRepository propietarioRepository;

    // 1. Lista propietarios
    @GetMapping
    public String listarPropietarios(Model model) {
        model.addAttribute("propietarios", propietarioRepository.findAll());
        return "propietario/lista"; // Esto mapea a la plantilla Thymeleaf: src/main/resources/templates/propietario/lista.html
    }

    // 2. Mostrar formulario para Crear Propietario (CRUD: Crear)
    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("propietario", new Propietario());
        return "propietario/form"; // Mapea a src/main/resources/templates/propietario/form.html
    }

    // 3. Guardar Propietario (CRUD: Crear/Editar)
    @PostMapping("/guardar")
    public String guardarPropietario(@ModelAttribute("propietario") Propietario propietario) {
        // Aquí se pueden añadir Validaciones básicas
        propietarioRepository.save(propietario);
        return "redirect:/propietarios?success";
    }

    // 4. Mostrar formulario para Editar Propietario (CRUD: Editar)
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        propietarioRepository.findById(id).ifPresent(propietario -> model.addAttribute("propietario", propietario));
        return "propietario/form";
    }

    // 5. Eliminar Propietario (CRUD: Eliminar)
    @GetMapping("/eliminar/{id}")
    public String eliminarPropietario(@PathVariable Long id) {
        propietarioRepository.deleteById(id);
        return "redirect:/propietarios?deleted";
    }
}

