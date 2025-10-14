package com.proyecto.feria.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "feriante")
public class Feriante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true, length = 7)
    private Long id;
    @Column(nullable = false)
    private String nombreFeriante;
    @Column(nullable = false)
    private String apellidoFeriante;
    @Column(nullable = false, unique = true)
    private String dniFeriante;
    @Column
    private String celularFeriante;
    @Column
    private String emailFeriante;
    @Column(nullable = false)
    private String emprendimiento;
    @Column(nullable = false)
    private String categoria;
    @Column(nullable = false)
    private Boolean comite;
    @Column(nullable = false)
    private Boolean puesto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreFeriante() {
        return nombreFeriante;
    }

    public void setNombreFeriante(String nombreFeriante) {
        this.nombreFeriante = nombreFeriante;
    }

    public String getApellidoFeriante() {
        return apellidoFeriante;
    }

    public void setApellidoFeriante(String apellidoFeriante) {
        this.apellidoFeriante = apellidoFeriante;
    }

    public String getDniFeriante() {
        return dniFeriante;
    }

    public void setDniFeriante(String dniFeriante) {
        this.dniFeriante = dniFeriante;
    }

    public String getCelularFeriante() {
        return celularFeriante;
    }

    public void setCelularFeriante(String celularFeriante) {
        this.celularFeriante = celularFeriante;
    }

    public String getEmailFeriante() {
        return emailFeriante;
    }

    public void setEmailFeriante(String emailFeriante) {
        this.emailFeriante = emailFeriante;
    }

    public String getEmprendimiento() {
        return emprendimiento;
    }

    public void setEmprendimiento(String emprendimiento) {
        this.emprendimiento = emprendimiento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean getComite() {
        return comite;
    }

    public void setComite(Boolean comite) {
        this.comite = comite;
    }

    public Boolean getPuesto() {
        return puesto;
    }

    public void setPuesto(Boolean puesto) {
        this.puesto = puesto;
    }

}
