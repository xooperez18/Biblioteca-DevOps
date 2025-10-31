package com.inube.microservicio_prestamos.repository;
import com.inube.microservicio_prestamos.model.Devoluciones;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DevolucionesRepository extends JpaRepository<Devoluciones, Long> {
}