package sigimoc.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;

    private String estado;

    private String prioridad;

    private String proveedor;

    private Double costo;

    private LocalDate fechaProgramada;

    private LocalDate fechaRealizada;

    private String observaciones;

    private String contactoTelefono;

    @ManyToOne
    @JoinColumn(name = "activo_id")
    private Activo activo;

    public Mantenimiento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public Double getCosto() {
        return costo;
    }
    
    public String getEstado() {
        return estado;
    }

    public String getPrioridad() {
        return prioridad;
    }
    public String getProveedor() {
        return proveedor;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalDate getFechaRealizada() {
        return fechaRealizada;
    }

    public void setFechaRealizada(LocalDate fechaRealizada) {
        this.fechaRealizada = fechaRealizada;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getContactoTelefono() {
        return contactoTelefono;
    }

    public void setContactoTelefono(String contactoTelefono) {
        this.contactoTelefono = contactoTelefono;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public Activo getActivo() {
        return activo;
    }

    public void setActivo(Activo activo) {
        this.activo = activo;
    }
}