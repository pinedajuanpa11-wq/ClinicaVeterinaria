package com.example.demo.controller;


import com.example.demo.model.Propietario;
import com.example.demo.repository.PropietarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class PropietarioController
{
    @Autowired
    private PropietarioRepository propietarioRepository;

    @GetMapping
    public List<Propietario> getAll()
    {
        return propietarioRepository.findAll();
    }
}
