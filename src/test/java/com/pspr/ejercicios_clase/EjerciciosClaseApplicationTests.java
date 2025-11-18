package com.pspr.ejercicios_clase;

import com.pspr.ejercicios_clase.dao.EmpresaDAO;
import com.pspr.ejercicios_clase.model.Empresa;
import com.pspr.ejercicios_clase.util.ConexionBD;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EjerciciosClaseApplicationTests {

    @Test
    void conexionBD(){
        assertNotNull(ConexionBD.conectar());
    }

    @Test
    void listarEmpresas(){
        Connection conexion = ConexionBD.conectar();
        EmpresaDAO empresaDAO = new EmpresaDAO(conexion);
        try {
            List<Empresa> listaEmpresas = empresaDAO.listar();
            System.out.println(listaEmpresas);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void buscarPorId(){
        Connection conexion = ConexionBD.conectar();
        EmpresaDAO empresaDAO = new EmpresaDAO(conexion);

        try {
            Empresa e = empresaDAO.buscarPorId(2);
            System.out.printf(String.valueOf(e));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

	@Test
	void contextLoads() {
	}

}
