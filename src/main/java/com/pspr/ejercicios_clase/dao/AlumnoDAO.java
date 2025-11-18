package com.pspr.ejercicios_clase.dao;

import com.pspr.ejercicios_clase.model.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {
    private Connection conexion;

    public AlumnoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    //Listar todos los alumnos
    public List<Alumno> listar() throws SQLException {
        List<Alumno> alumnos = new ArrayList<>();

        String sql = "select * from alumno";
        Statement statement = conexion.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        Alumno alumno = null;

        while (resultSet.next()){
            alumno = new Alumno(
                    resultSet.getInt("id_alumno"),
                    resultSet.getString("nombre"),
                    resultSet.getString("sector"),
                    resultSet.getString("telefono"),
                    resultSet.getString("email"),
                    resultSet.getString("direccion"));

                    alumnos.add(alumno);
        }
        return alumnos;
    }

    //Buscar un alumno por su ID
    public Alumno buscarPorId(int id) throws SQLException {
        // Consulta con parametros
        String sql = "SELECT * FROM alumno WHERE id_alumno = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        int idAlumno;
        String nombreAlumno, sector, telefono, email, direccion;
        Alumno alumno = null;
        //Recorrer el listado de empresas del ResultSet
        while (rs.next()){
            idAlumno = rs.getInt("id_alumno");
            nombreAlumno = rs.getString("nombre");
            sector = rs.getString("sector");
            telefono = rs.getString("telefono");
            email = rs.getString("email");
            direccion = rs.getString("direccion");

            alumno = new Alumno(idAlumno, nombreAlumno, sector, telefono, email, direccion);
        }
        return alumno;
    }

    //Insertar una nuevo alumno
    public int insertar(Alumno alumno) throws SQLException {
        //Modificacion con parametros
        String sql = "INSERT INTO alumno (nombre, sector, telefono, email, direccion) " +
                "VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, alumno.getNombre()); // primer valor ?
        ps.setString(2, alumno.getSector());
        ps.setString(3, alumno.getTelefono());
        ps.setString(4, alumno.getEmail());
        ps.setString(5, alumno.getDireccion());

        int registrosAfectados = ps.executeUpdate();
        // conexion.commit(); // No necesario si autoCommit esta activado en la conexión
        return registrosAfectados;
    }

    //Actualizar los datos de un alumno
    public int actualizar(Alumno alumno) throws SQLException {
        String sql = "UPDATE alumno SET " + "nombre=?, sector=?, " +
                "telefono=?, email=?, direccion=? " +
                "WHERE id_alumno=?";

        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, alumno.getNombre()); // primer valor ?
        ps.setString(2, alumno.getSector());
        ps.setString(3, alumno.getTelefono());
        ps.setString(4, alumno.getEmail());
        ps.setString(5, alumno.getDireccion());
        ps.setInt(6, alumno.getId_alumno());

        int registrosAfectados = ps.executeUpdate();
        return registrosAfectados;
    }

    //Eliminar un alumno por su ID
    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM alumno Where id_alumno = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        int registrosAfectados = ps.executeUpdate();
        return registrosAfectados;
    }

    //Consultar alumno por sector
    public List<Alumno> consultarAlumnosPorSector(String sector) throws SQLException {
        // Consulta con parametros
        List<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM alumno WHERE sector = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, sector);
        ResultSet rs = ps.executeQuery();

        Alumno a = null;
        //Recorrer el listado de alumnos del ResultSet
        while (rs.next()){
            a = new Alumno(
                    rs.getInt("id_alumno"),
                    rs.getString("nombre"),
                    rs.getString("sector"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("direccion")
            );
            alumnos.add(a);
        }
        return alumnos;
    }
}
