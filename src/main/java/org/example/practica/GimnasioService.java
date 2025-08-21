package org.example.practica;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public class GimnasioService {
    @Autowired
    private final GimnasioRepository gimnasioRepository;

    public GimnasioService(GimnasioRepository gimnasioRepository) {
        this.gimnasioRepository = gimnasioRepository;
    }

    // Crear un nuevo producto
    public Gimnasio save(Gimnasio gimnasio) {
        return gimnasioRepository.save(gimnasio);
    }

    // Leer un producto por ID
    public Optional<Gimnasio> findById(Long id) {
        return gimnasioRepository.findById(id);
    }

    // Leer todos los productos
    public List<Gimnasio> findAll() {
        return gimnasioRepository.findAll();
    }

    // Actualizar un producto
    public Gimnasio update(Gimnasio gimnasio) {
        if (gimnasioRepository.existsById(gimnasio.getId())) {
            return gimnasioRepository.save(gimnasio);
        }
        throw new RuntimeException("Producto no encontrado con id: " + gimnasio.getId());
    }

    // Eliminar un producto por ID
    public void deleteById(Long id) {
        if (gimnasioRepository.existsById(id)) {
            gimnasioRepository.deleteById(id);
        } else {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
    }
}