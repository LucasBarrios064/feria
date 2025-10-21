package com.proyecto.feria.Model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "feria")
public class Feria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titulo;
    @Column(nullable = false)
    private Double gastos;
    @Column(nullable = false)
    private LocalDate fecha;
    @Column(nullable = false)
    private LocalTime horaInicio;
    @Column(nullable = false)
    private LocalTime horaFin;
    @Column(nullable = false)
    private String ubicacion;

    @ManyToMany
    @JoinTable(name = "feria_feriante", joinColumns = @JoinColumn(name = "feria_id"), inverseJoinColumns = @JoinColumn(name = "feriante_id"))
    private List<Feriante> feriantes = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "feria_carrito", joinColumns = @JoinColumn(name = "feria_id"), inverseJoinColumns = @JoinColumn(name = "carrito_id"))
    private List<Carrito> carritos = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "entretenimientos_feria", joinColumns = @JoinColumn(name = "feria_id"))
    private List<Entretenimiento> entretenimientos = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getGastos() {
        return gastos;
    }

    public void setGastos(Double gastos) {
        this.gastos = gastos;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public List<Feriante> getFeriantes() {
        return feriantes;
    }

    public void setFeriantes(List<Feriante> feriantes) {
        this.feriantes = feriantes;
    }

    public List<Carrito> getCarritos() {
        return carritos;
    }

    public void setCarritos(List<Carrito> carritos) {
        this.carritos = carritos;
    }

    public List<Entretenimiento> getEntretenimientos() {
        return entretenimientos;
    }

    public void setEntretenimientos(List<Entretenimiento> entretenimientos) {
        this.entretenimientos = entretenimientos;
    }
}
