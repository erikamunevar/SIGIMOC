package sigimoc.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "costos")
public class Costo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recurso;

    private String categoria;

    private Double costoMensual;

    private Double costoAnual;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecurso() {
        return recurso;
    }

    public void setRecurso(String recurso) {
        this.recurso = recurso;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getCostoMensual() {
        return costoMensual;
    }

    public void setCostoMensual(Double costoMensual) {
        this.costoMensual = costoMensual;
    }

    public Double getCostoAnual() {
        return costoAnual;
    }

    public void setCostoAnual(Double costoAnual) {
        this.costoAnual = costoAnual;
    }
}