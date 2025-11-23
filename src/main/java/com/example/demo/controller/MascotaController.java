package com.example.demo.controller;


import com.example.demo.model.Mascota;
import com.example.demo.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")

public class MascotaController
{
    @Autowired
    private MascotaRepository propietarioRepository;

    @GetMapping
    public List<Mascota> getAll()
    {
        return propietarioRepository.findAll();
    }
}
