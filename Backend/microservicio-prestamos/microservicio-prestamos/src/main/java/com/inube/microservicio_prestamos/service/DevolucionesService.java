package com.inube.microservicio_prestamos.service;

import com.inube.microservicio_prestamos.model.Devoluciones;
import com.inube.microservicio_prestamos.model.Prestamo;
import com.inube.microservicio_prestamos.repository.DevolucionesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DevolucionesService {

    private final DevolucionesRepository devolucionesRepository;

    public DevolucionesService(DevolucionesRepository devolucionesRepository){
        this.devolucionesRepository = devolucionesRepository;
    }

    public List<Devoluciones> listarTodas(){
        return devolucionesRepository.findAll();
    }
    public Optional<Devoluciones> buscarPorId(Long id) {
        return devolucionesRepository.findById(id);
    }

    public Devoluciones guardar(Devoluciones devoluciones) {
        return devolucionesRepository.save(devoluciones);
    }

    public void eliminar(Long id) {
        devolucionesRepository.deleteById(id);
    }
}