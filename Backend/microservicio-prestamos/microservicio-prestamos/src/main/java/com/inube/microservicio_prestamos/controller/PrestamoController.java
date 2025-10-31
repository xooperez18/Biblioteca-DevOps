package com.inube.microservicio_prestamos.controller;

import com.inube.microservicio_prestamos.model.Prestamo;
import com.inube.microservicio_prestamos.service.PrestamoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService){
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public List<Prestamo> listar(){
        return prestamoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Prestamo> obtenerPorId(@PathVariable Integer id) {
        return prestamoService.buscarPorId(id);
    }

    @PostMapping
    public Prestamo crear(@RequestBody Prestamo prestamo) {
        return prestamoService.guardar(prestamo);
    }

    @PutMapping("/{id}")
    public Prestamo actualizar(@PathVariable Integer id, @RequestBody Prestamo prestamo) {
        prestamo.setIdPrestamo(id);
        return prestamoService.guardar(prestamo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        prestamoService.eliminar(id);
    }
}
