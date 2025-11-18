package com.pspr.ejercicios_clase.service;

import com.pspr.ejercicios_clase.dao.PracticaDAO;
import com.pspr.ejercicios_clase.model.Practica;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PracticaService {
    private PracticaDAO practicaDAO;
    // Inicializar el DAO recibiendo la conexión
    public PracticaService(Connection conexion) {
        this.practicaDAO = new PracticaDAO(conexion);
    }
    // listar todas los practicas
    public List<Practica> listarPracticas() {
        try {
            return practicaDAO.listarPractica();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar practicas", e);
        }
    }
}
