package com.pspr.ejercicios_clase;

import com.pspr.ejercicios_clase.dao.PracticaDAO;
import com.pspr.ejercicios_clase.model.Practica;
import com.pspr.ejercicios_clase.util.ConexionBD;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class PracticasTest {
    @Test
    void conexionBD(){
        assertNotNull(ConexionBD.conectar());
    }

    @Test
    void listarPracticas(){
        Connection conexion = ConexionBD.conectar();
        PracticaDAO practicaDAO = new PracticaDAO(conexion);
        try {
            List<Practica> listaPracticas = practicaDAO.listarPractica();
            System.out.println(listaPracticas);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
