package com.example.demo.controller;


import com.example.demo.model.Mascota;
import com.example.demo.repository.MascotaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascota")
@CrossOrigin(origins = "*")

public class MascotaRestController
{
    @Autowired
    private MascotaRepository mascotaRepository;

    @GetMapping
    public List<Mascota> getAll()
    {
        return mascotaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> getMascotaById(@PathVariable Long id) {
        return mascotaRepository.findById (id)
                .map(mascota -> new ResponseEntity<>(mascota, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping
    public ResponseEntity<Mascota> createMascota(@Valid @RequestBody Mascota mascota) {
        try {
            Mascota nuevaMascota = mascotaRepository.save(mascota);
            return new ResponseEntity<>(nuevaMascota, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<Mascota> updateMascota(@PathVariable Long id,
                                                 @Valid @RequestBody Mascota mascota) {
        return mascotaRepository.findById(id)
                .map(mascotaExistente -> {

                    mascotaExistente.setNombre(mascota.getNombre());
                    mascotaExistente.setEspecie(mascota.getEspecie());
                    mascotaExistente.setEdad(mascota.getEdad());
                    mascotaExistente.setPropietario(mascota.getPropietario());

                    Mascota mascotaActualizada = mascotaRepository.save(mascotaExistente);
                    return new ResponseEntity<>(mascotaActualizada, HttpStatus.OK);

                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteMascota(@PathVariable Long id) {
        try {
            if (mascotaRepository.existsById(id)) {
                mascotaRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/count")
    public ResponseEntity<Long> countMascotas() {
        long count = mascotaRepository.count();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
}
