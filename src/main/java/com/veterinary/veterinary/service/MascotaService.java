/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.veterinary.veterinary.service;

import com.veterinary.veterinary.model.Mascota;
import com.veterinary.veterinary.model.Usuario;
import com.veterinary.veterinary.repository.MascotaRepository;
import com.veterinary.veterinary.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final UsuarioRepository usuarioRepository;

    public MascotaService(MascotaRepository mascotaRepository, UsuarioRepository usuarioRepository) {
        this.mascotaRepository = mascotaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // Crear mascota con validaciones
    public Mascota crearMascota(Long usuarioId, Mascota mascota) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado"); // aquí luego se maneja con error 404
        }

        Usuario usuario = usuarioOpt.get();

        if (usuario.getMascotas().size() >= 3) {
            throw new RuntimeException("El usuario ya tiene 3 mascotas"); // aquí luego será error 409
        }

        mascota.setUsuario(usuario);
        return mascotaRepository.save(mascota);
    }

    // Listar todas las mascotas
    public List<Mascota> listarMascotas() {
        return mascotaRepository.findAll();
    }

    // Buscar mascota por ID
    public Optional<Mascota> buscarPorId(Long id) {
        return mascotaRepository.findById(id);
    }

    // Eliminar mascota
    public void eliminarMascota(Long id) {
        mascotaRepository.deleteById(id);
    }
}
