package com.pspr.ejercicios_clase.model;

import java.sql.Date;

public class Practica {
    private int id_practica;
    private Alumno alumno; // Asociación 1:N
    private Empresa empresa; // Asociación 1:N
    private Date fechaInicio;
    private Date fechaFin;
    private String estado; //"activa", "finalizada", "cancelada"

    public Practica(int id_practica, Alumno alumno, Empresa empresa, Date fechaInicio, Date fechaFin, String estado) {
        this.id_practica = id_practica;
        this.alumno = alumno;
        this.empresa = empresa;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public int getId_practica() {
        return id_practica;
    }

    public void setId_practica(int id_practica) {
        this.id_practica = id_practica;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Practica{" +
                "id_practica=" + id_practica +
                ", alumno=" + alumno +
                ", empresa=" + empresa +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", estado='" + estado + '\'' +
                '}';
    }
}