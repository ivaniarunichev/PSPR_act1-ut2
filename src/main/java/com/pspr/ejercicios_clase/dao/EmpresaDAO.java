package com.pspr.ejercicios_clase.dao;

import com.pspr.ejercicios_clase.model.Empresa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpresaDAO {
    private Connection conexion;

    // Recibe la conexión de BD inicializada //
    public EmpresaDAO(Connection conexion) {
        this.conexion = conexion;
    }

    //Listar todas las empresas
    public List<Empresa> listar() throws SQLException {
        List<Empresa> lista = new ArrayList<>();
        // Consulta sin parametros
        String sql = "SELECT * FROM empresa";
        Statement st = conexion.createStatement();
        ResultSet rs = st.executeQuery(sql);

        int idEmpresa;
        String nombreEmpresa, sector, telefono, email, direccion;
        //Recorrer el listado de empresas del ResultSet
        while (rs.next()){
            idEmpresa = rs.getInt("id_empresa");
            nombreEmpresa = rs.getString("nombre");
            sector = rs.getString("sector");
            telefono = rs.getString("telefono");
            email = rs.getString("email");
            direccion = rs.getString("direccion");

            //Construir objeto empresa y añadirlo a una lista
            Empresa empresa = new Empresa(idEmpresa, nombreEmpresa, sector, telefono, email, direccion);
            lista.add(empresa);
        }
        return lista;
    }

    //Buscar una empresa por su ID
    public Empresa buscarPorId(int id) throws SQLException {
        // Consulta con parametros
        String sql = "SELECT * FROM empresa WHERE id_empresa = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        int idEmpresa;
        String nombreEmpresa, sector, telefono, email, direccion;
        Empresa empresa = null;
        //Recorrer el listado de empresas del ResultSet
        while (rs.next()){
            idEmpresa = rs.getInt("id_empresa");
            nombreEmpresa = rs.getString("nombre");
            sector = rs.getString("sector");
            telefono = rs.getString("telefono");
            email = rs.getString("email");
            direccion = rs.getString("direccion");

            empresa = new Empresa(idEmpresa, nombreEmpresa, sector, telefono, email, direccion);
        }
        return empresa;
    }

    //Insertar una nueva empresa
    public int insertar(Empresa empresa) throws SQLException {
        //Modificacion con parametros
        String sql = "INSERT INTO empresa (nombre, sector, telefono, email, direccion) " +
                "VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, empresa.getNombre()); // primer valor ?
        ps.setString(2, empresa.getSector());
        ps.setString(3, empresa.getTelefono());
        ps.setString(4, empresa.getEmail());
        ps.setString(5, empresa.getDireccion());

        int registrosAfectados = ps.executeUpdate();
        // conexion.commit(); // No necesario si autoCommit esta activado en la conexión
        return registrosAfectados;
    }

    //Actualizar los datos de una empresa
    public int actualizar(Empresa empresa) throws SQLException {
        String sql = "UPDATE empresa SET " + "nombre=?, sector=?, " +
                "telefono=?, email=?, direccion=? " +
                "WHERE id_empresa=?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, empresa.getNombre()); // primer valor ?
        ps.setString(2, empresa.getSector());
        ps.setString(3, empresa.getTelefono());
        ps.setString(4, empresa.getEmail());
        ps.setString(5, empresa.getDireccion());
        ps.setInt(6, empresa.getId_empresa());

        int registrosAfectados = ps.executeUpdate();
        return registrosAfectados;
    }

    //Eliminar una empresa por su ID
    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM empresa Where id_empresa = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        int registrosAfectados = ps.executeUpdate();
        return registrosAfectados;
    }
}
