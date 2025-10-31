package com.inube.microservicio_prestamos.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "DEVOLUCIONES")
public class Devoluciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DEVOLUCION")
    private Long idDevolucion;

    @Column(name = "ID_PRESTAMO", nullable = false)
    private Long idPrestamo;

    @Column(name = "FECHA_DEVOLUCION", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaDevolucion;

    @Column(name = "FECHA_ENTREGA")
    @Temporal(TemporalType.DATE)
    private Date fechaEntrega;

    @Column(name = "COSTO_MULTA", precision = 10, scale = 2)
    private BigDecimal costoMulta;

    @Column(name = "OBSERVACIONES", length = 100)
    private String observaciones;

    @Column(name = "ESTATUSREGISTRO", nullable = false)
    private Integer estatusRegistro;

    @Column(name = "FECHACREACION", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;

    @Column(name = "USUARIOCREACION", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "FECHAMODIFICACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModificacion;

    @Column(name = "USUARIOMODIFICACION", length = 100)
    private String usuarioModificacion;

    @Column(name = "OBSREGISTRO", length = 100)
    private String obsRegistro;

    // Getters y Setters
    public Long getIdDevolucion() { return idDevolucion; }
    public void setIdDevolucion(Long idDevolucion) { this.idDevolucion = idDevolucion; }

    public Long getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(Long idPrestamo) { this.idPrestamo = idPrestamo; }

    public Date getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(Date fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public BigDecimal getCostoMulta() { return costoMulta; }
    public void setCostoMulta(BigDecimal costoMulta) { this.costoMulta = costoMulta; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public Integer getEstatusRegistro() { return estatusRegistro; }
    public void setEstatusRegistro(Integer estatusRegistro) { this.estatusRegistro = estatusRegistro; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }

    public Date getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(Date fechaModificacion) { this.fechaModificacion = fechaModificacion; }

    public String getUsuarioModificacion() { return usuarioModificacion; }
    public void setUsuarioModificacion(String usuarioModificacion) { this.usuarioModificacion = usuarioModificacion; }

    public String getObsRegistro() { return obsRegistro; }
    public void setObsRegistro(String obsRegistro) { this.obsRegistro = obsRegistro; }
}
