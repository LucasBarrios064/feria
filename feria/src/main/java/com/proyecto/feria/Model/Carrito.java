package com.proyecto.feria.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "carrito")
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true, length = 7)
    private Long id;
    @Column(nullable = false)
    private String nombreCarrito;
    @Column(nullable = false)
    private String apellidoCarrito;
    @Column(nullable = false, unique = true)
    private String dniCarrito;
    @Column
    private String celularCarrito;
    @Column
    private String emailCarrito;
    @Column(nullable = false)
    private String emprendimiento;
    @Column(nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private Boolean agua;
    @Column(nullable = false)
    private Boolean eElectrica;
    @Column(nullable = false)
    private Boolean gas;
    @Column(nullable = false)
    private int libretaS;
    @Column(nullable = false)
    private int habilitacionM;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCarrito() {
        return nombreCarrito;
    }

    public void setNombreCarrito(String nombreCarrito) {
        this.nombreCarrito = nombreCarrito;
    }

    public String getApellidoCarrito() {
        return apellidoCarrito;
    }

    public void setApellidoCarrito(String apellidoCarrito) {
        this.apellidoCarrito = apellidoCarrito;
    }

    public String getDniCarrito() {
        return dniCarrito;
    }

    public void setDniCarrito(String dniCarrito) {
        this.dniCarrito = dniCarrito;
    }

    public String getCelularCarrito() {
        return celularCarrito;
    }

    public void setCelularCarrito(String celularCarrito) {
        this.celularCarrito = celularCarrito;
    }

    public String getEmailCarrito() {
        return emailCarrito;
    }

    public void setEmailCarrito(String emailCarrito) {
        this.emailCarrito = emailCarrito;
    }

    public String getEmprendimiento() {
        return emprendimiento;
    }

    public void setEmprendimiento(String emprendimiento) {
        this.emprendimiento = emprendimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getAgua() {
        return agua;
    }

    public void setAgua(Boolean agua) {
        this.agua = agua;
    }

    public Boolean getGas() {
        return gas;
    }

    public void setGas(Boolean gas) {
        this.gas = gas;
    }

    public int getHabilitacionM() {
        return habilitacionM;
    }

    public void setHabilitacionM(int habilitacionM) {
        this.habilitacionM = habilitacionM;
    }

    public int getLibretaS() {
        return libretaS;
    }

    public void setLibretaS(int libretaS) {
        this.libretaS = libretaS;
    }

    public Boolean geteElectrica() {
        return eElectrica;
    }

    public void seteElectrica(Boolean eElectrica) {
        this.eElectrica = eElectrica;
    }
}
