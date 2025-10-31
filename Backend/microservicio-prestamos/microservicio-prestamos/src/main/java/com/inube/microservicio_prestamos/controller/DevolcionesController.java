package com.inube.microservicio_prestamos.controller;

import com.inube.microservicio_prestamos.model.Devoluciones;
import com.inube.microservicio_prestamos.service.DevolucionesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/devoluciones")
public class DevolcionesController {

    private final DevolucionesService devolucionesService;

    public DevolcionesController (DevolucionesService devolucionesService){
        this.devolucionesService = devolucionesService;
    }

    @GetMapping
    public List<Devoluciones> listar(){
        return devolucionesService.listarTodas();
    }

    @GetMapping("/{id}")
    public Optional<Devoluciones> obtenerPorId(@PathVariable Long id) {
        return devolucionesService.buscarPorId(id);
    }

    @PostMapping
    public Devoluciones crear(@RequestBody Devoluciones devoluciones) {
        return devolucionesService.guardar(devoluciones);
    }

    @PutMapping("/{id}")
    public Devoluciones actualizar(@PathVariable Long id, @RequestBody Devoluciones devoluciones) {
        devoluciones.setIdPrestamo(id);
        return devolucionesService.guardar(devoluciones);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        devolucionesService.eliminar(id);
    }

}
