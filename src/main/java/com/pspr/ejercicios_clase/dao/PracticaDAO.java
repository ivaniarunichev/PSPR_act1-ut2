package com.pspr.ejercicios_clase.dao;

import com.pspr.ejercicios_clase.model.Alumno;
import com.pspr.ejercicios_clase.model.Empresa;
import com.pspr.ejercicios_clase.model.Practica;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PracticaDAO {
    private Connection conexion;

    public PracticaDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public List<Practica> listarPractica() throws SQLException {
        List<Practica> practicas = new ArrayList<>();

        String sql = "select " +
                "p.id_practica, p.fecha_inicio, p.fecha_fin, p.estado, " +
                "a.id_alumno, a.nombre, a.sector, a.telefono, a.email, a.direccion, " +
                "e.id_empresa, e.nombre, e.sector, e.telefono, e.email, e.direccion " +
                "from practica p " +

                "inner join alumno a on p.id_alumno = a.id_alumno " +
                "inner join empresa e on p.id_empresa = e.id_empresa " +
                "order by p.fecha_inicio desc;";
        Statement statement = conexion.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        Alumno alumno = null;
        Empresa empresa = null;
        Practica practica = null;

        while (resultSet.next()){
            //leer datos alumno
            alumno = new Alumno(
                    resultSet.getInt("id_alumno"),
                    resultSet.getString("nombre"),
                    resultSet.getString("sector"),
                    resultSet.getString("telefono"),
                    resultSet.getString("email"),
                    resultSet.getString("direccion"));
            //leer datos de la empresa

            empresa = new Empresa(
                    resultSet.getInt("id_empresa"),
                    resultSet.getString("nombre"),
                    resultSet.getString("sector"),
                    resultSet.getString("telefono"),
                    resultSet.getString("email"),
                    resultSet.getString("direccion"));
            //leer los datos de la practica
            //alumnos.add(alumno);

            practica = new Practica(resultSet.getInt("id_practica"),
                    alumno,
                    empresa,
                    resultSet.getDate("fecha_inicio"),
                    resultSet.getDate("fecha_fin"),
                    resultSet.getString("estado"));

            practicas.add(practica);
        }
        return practicas;
    }
}
