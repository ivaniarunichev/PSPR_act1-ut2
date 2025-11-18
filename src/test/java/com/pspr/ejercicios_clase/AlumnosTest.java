package com.pspr.ejercicios_clase;

import com.pspr.ejercicios_clase.dao.AlumnoDAO;
import com.pspr.ejercicios_clase.model.Alumno;
import com.pspr.ejercicios_clase.util.ConexionBD;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class AlumnosTest {

    @Test
    void conexionBD(){
        assertNotNull(ConexionBD.conectar());
    }

    @Test
    void listarAlumnos(){
        Connection conexion = ConexionBD.conectar();
        AlumnoDAO alumnoDAO = new AlumnoDAO(conexion);
        try {
            List<Alumno> listaAlumnos = alumnoDAO.listar();
            System.out.println(listaAlumnos);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void buscarPorId(){
        Connection conexion = ConexionBD.conectar();
        AlumnoDAO alumnoDAO = new AlumnoDAO(conexion);

        try {
            Alumno a = alumnoDAO.buscarPorId(2);
            System.out.printf(String.valueOf(a));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void contextLoads() {
    }

}