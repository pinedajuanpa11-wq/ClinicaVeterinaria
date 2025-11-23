package com.example.demo.controller;

import com.example.demo.model.Propietario;
import com.example.demo.repository.PropietarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propietario")
@CrossOrigin(origins = "*")
public class PropietarioRestController {

    @Autowired
    private PropietarioRepository propietarioRepository;


    @GetMapping
    public List<Propietario> getAll() {
        return propietarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Propietario> getById(@PathVariable Long id) {
        return propietarioRepository.findById(id)
                .map(prop -> new ResponseEntity<>(prop, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping
    public ResponseEntity<Propietario> crear(@Valid @RequestBody Propietario propietario) {
        try {
            Propietario nuevo = propietarioRepository.save(propietario);
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<Propietario> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Propietario datos) {

        return propietarioRepository.findById(id)
                .map(existente -> {

                    existente.setNombre(datos.getNombre());
                    existente.setDocumento(datos.getDocumento());
                    existente.setTelefono(datos.getTelefono());

                    Propietario actualizado = propietarioRepository.save(existente);

                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminar(@PathVariable Long id) {
        try {
            if (propietarioRepository.existsById(id)) {
                propietarioRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
