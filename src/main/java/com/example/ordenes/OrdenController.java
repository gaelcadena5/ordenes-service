package com.example.ordenes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ordenes")
public class OrdenController {

    @Autowired
    private OrdenRepository repository;

    @PostMapping
    public Orden create(@RequestBody Orden orden) {
        orden.setStatus("PENDIENTE");
        return repository.save(orden);
    }

    @GetMapping("/{id}")
    public Orden getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    @GetMapping("/usuarios/{id}")
    public List<Orden> getByUsuario(@PathVariable String id) {
        return repository.findByUsuarioId(id);
    }

    @PutMapping("/{id}/status")
    public Orden updateStatus(@PathVariable String id, @RequestParam String status) {
        Orden orden = repository.findById(id).orElse(null);
        if (orden != null) {
            orden.setStatus(status);
            return repository.save(orden);
        }
        return null;
    }
}
