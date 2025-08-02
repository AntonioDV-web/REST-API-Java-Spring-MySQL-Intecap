package com.parqueo.api.controllers;


import com.parqueo.api.models.Vehiculo;
import com.parqueo.api.repositories.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @PostMapping("/ingreso")
    public Vehiculo registrarIngreso(@RequestBody Vehiculo vehiculo){
        vehiculo.setHoraIngreso(LocalDateTime.now());
        return vehiculoRepository.save(vehiculo);
    }

    @PutMapping("/salida/{id}")
    public ResponseEntity<Vehiculo> registrarSalida(@PathVariable Long id){
        Optional<Vehiculo> vehiculoOptional = vehiculoRepository.findById(id);
        if(vehiculoOptional.isPresent()){
            Vehiculo vehiculo = vehiculoOptional.get();
            vehiculo.setHoraSalida(LocalDateTime.now());
            return ResponseEntity.ok(vehiculoRepository.save(vehiculo));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Vehiculo> listarVehiculos(){
        return vehiculoRepository.findAll();
    }

}
