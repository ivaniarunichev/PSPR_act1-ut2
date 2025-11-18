package com.pspr.ejercicios_clase.service;

import com.pspr.ejercicios_clase.dao.AlumnoDAO;
import com.pspr.ejercicios_clase.model.Alumno;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class AlumnoServices {
    private AlumnoDAO alumnoDAO;
    // Inicializar el DAO recibiendo la conexión
    public AlumnoServices(Connection conexion) {
        this.alumnoDAO = new AlumnoDAO(conexion);
    }
    // listar todas los alumnos
    public List<Alumno> listarAlumnos() {
        try {
            return alumnoDAO.listar();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar alumnos", e);
        }
    }

    // Buscar alumno por ID
    public Alumno buscarPorId(int id) {
        try {
            return alumnoDAO.buscarPorId(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar alumno", e);
        }
    }

    //Insertar nueva alumno
    public void insertarAlumno(Alumno alumno) {
        try {
            alumnoDAO.insertar(alumno);
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar alumno", e);
        }
    }
    //Actualizar alumno existente
    public void actualizarAlumno(Alumno alumno) {
        try {
            alumnoDAO.actualizar(alumno);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar alumno", e);
        }
    }
    // Eliminar alumno
    public void eliminarAlumno(int id) {
        try {
            alumnoDAO.eliminar(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar alumno", e);
        }
    }
}