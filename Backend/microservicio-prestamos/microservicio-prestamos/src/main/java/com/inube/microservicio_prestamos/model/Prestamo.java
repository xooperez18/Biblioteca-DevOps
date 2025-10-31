package com.inube.microservicio_prestamos.model;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "PRESTAMOS")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PRESTAMO")
    private int idPrestamo;


    @Column(name = "ID_PERSONA")
    private int idPersona;

    @Column(name = "FECHA_PRESTAMO", nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaPrestamo;

    @Column(name = "FECHA_DEVOLUCION", nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaDevolucion;

    @Column(name = "ESTATUSREGISTRO", nullable = false)
    private Integer estatusRegistro;

    @Column(name = "FECHACREACION", nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaCreacion;

    @Column(name = "USUARIOCREACION", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "FECHAMODIFICACION", nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaModificacion;

    @Column(name = "USUARIOMODIFICACION", length = 100)
    private String usuarioModificacion;

    @Column(name = "OBSREGISTRO", length = 100)
    private String obsRegistro;

    //Getters y Setters


    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public Integer getEstatusRegistro() {
        return estatusRegistro;
    }

    public void setEstatusRegistro(Integer estatusRegistro) {
        this.estatusRegistro = estatusRegistro;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public LocalDate getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDate fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public String getObsRegistro() {
        return obsRegistro;
    }

    public void setObsRegistro(String obsRegistro) {
        this.obsRegistro = obsRegistro;
    }
}
