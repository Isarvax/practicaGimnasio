package org.example.practica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/gimnasios")
public class GimnasioController {
    @Autowired
    private final GimnasioService gimnasioService;

    public GimnasioController(GimnasioService gimnasioService) {
        this.gimnasioService = gimnasioService;
    }

    @PostMapping
    public ResponseEntity<Gimnasio> createProducto(@RequestBody Gimnasio gimnasio) {
        Gimnasio savedGimnasio = gimnasioService.save(gimnasio);
        return ResponseEntity.ok(savedGimnasio);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gimnasio> getProductoById(@PathVariable Long id) {
        Optional<Gimnasio> producto = gimnasioService.findById(id);
        return producto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Gimnasio>> getAllProductos() {
        List<Gimnasio> gimnasios = gimnasioService.findAll();
        return ResponseEntity.ok(gimnasios);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Gimnasio> updateProducto(@PathVariable Long id, @RequestBody Gimnasio gimnasio) {
        gimnasio.setId(id);
        try {
            Gimnasio updatedGimnasio = gimnasioService.update(gimnasio);
            return ResponseEntity.ok(updatedGimnasio);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        try {
            gimnasioService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}