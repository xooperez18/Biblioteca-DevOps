package com.inube.microservicio_prestamos.repository;

import com.inube.microservicio_prestamos.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepository extends JpaRepository<Prestamo, Integer>  {
}
