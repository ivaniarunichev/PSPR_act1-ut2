package com.pspr.ejercicios_clase.service;

import com.pspr.ejercicios_clase.dao.EmpresaDAO;
import com.pspr.ejercicios_clase.model.Empresa;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EmpresaService {
    private EmpresaDAO empresaDAO;
    // Inicializar el DAO recibiendo la conexión
    public EmpresaService(Connection conexion) {
        this.empresaDAO = new EmpresaDAO(conexion);
    }
    // listar todas las empresas
    public List<Empresa> listarEmpresas() {
        try {
            return empresaDAO.listar();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar empresas", e);
        }
    }

    // Buscar empresa por ID
    public Empresa buscarPorId(int id) {
        try {
            return empresaDAO.buscarPorId(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar empresa", e);
        }
    }

    //Insertar nueva empresa
    public void insertarEmpresa(Empresa empresa) {
        try {
            empresaDAO.insertar(empresa);
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar empresa", e);
        }
    }
    //Actualizar empresa existente
    public void actualizarEmpresa(Empresa empresa) {
        try {
            empresaDAO.actualizar(empresa);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar empresa", e);
        }
    }
    // Eliminar empresa
    public void eliminarEmpresa(int id) {
        try {
            empresaDAO.eliminar(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar empresa", e);
        }
    }
}