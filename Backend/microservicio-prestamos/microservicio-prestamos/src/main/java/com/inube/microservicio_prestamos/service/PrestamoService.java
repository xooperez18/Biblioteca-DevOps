package com.inube.microservicio_prestamos.service;

import com.inube.microservicio_prestamos.model.Prestamo;
import com.inube.microservicio_prestamos.repository.PrestamoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository){
        this.prestamoRepository = prestamoRepository;
    }

    public List<Prestamo> listarTodos(){
        return prestamoRepository.findAll();
    }

    public Optional<Prestamo> buscarPorId(Integer id) {
        return prestamoRepository.findById(id);
    }

    public Prestamo guardar(Prestamo prestamo) {
        return prestamoRepository.save(prestamo);
    }

    public void eliminar(Integer id) {
        prestamoRepository.deleteById(id);
    }

}
