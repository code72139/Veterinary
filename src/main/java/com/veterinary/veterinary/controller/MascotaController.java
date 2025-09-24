/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.veterinary.veterinary.controller;

import com.veterinary.veterinary.model.Mascota;
import com.veterinary.veterinary.service.MascotaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    // Crear mascota
    @PostMapping
    public ResponseEntity<?> crearMascota(@RequestParam Long usuarioId, @RequestBody Mascota mascota) {
        try {
            return ResponseEntity.ok(mascotaService.crearMascota(usuarioId, mascota));
        } catch (RuntimeException e) {
            String mensaje = e.getMessage();
            if (mensaje.contains("no encontrado")) {
                return ResponseEntity.notFound().build(); // 404
            } else if (mensaje.contains("ya tiene 3 mascotas")) {
                return ResponseEntity.status(409).body(mensaje); // 409 Conflict
            }
            return ResponseEntity.badRequest().body(mensaje); // 400
        }
    }

    // Listar todas las mascotas
    @GetMapping
    public ResponseEntity<List<Mascota>> listarMascotas() {
        return ResponseEntity.ok(mascotaService.listarMascotas());
    }

    // Obtener mascota por ID
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerMascota(@PathVariable Long id) {
        return mascotaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar mascota
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarMascota(@PathVariable Long id, @RequestBody Mascota mascota) {
        try {
            Mascota existente = mascotaService.buscarPorId(id)
                    .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));

            existente.setNombre(mascota.getNombre());
            existente.setTipo(mascota.getTipo());
            existente.setFechaNacimiento(mascota.getFechaNacimiento());

            return ResponseEntity.ok(mascotaService.crearMascota(existente.getUsuario().getId(), existente));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar mascota
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMascota(@PathVariable Long id) {
        mascotaService.eliminarMascota(id);
        return ResponseEntity.noContent().build();
    }
}

