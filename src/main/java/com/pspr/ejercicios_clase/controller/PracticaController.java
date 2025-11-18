package com.pspr.ejercicios_clase.controller;

import com.pspr.ejercicios_clase.model.Practica;
import com.pspr.ejercicios_clase.service.PracticaService;
import com.pspr.ejercicios_clase.util.ConexionBD;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.util.List;

@RestController
@RequestMapping("/practicas")
public class PracticaController {
    private PracticaService practicaService;
    public PracticaController() {
// TODO: Crear conexión manualmente (sin @Autowired)
        Connection conexion = ConexionBD.conectar();
        this.practicaService = new PracticaService(conexion);
    }
    // GET - Listar todos los alumnos
    @GetMapping
    public List<Practica> listar() {
        System.out.println("GET - Listado de Practicas");
        return practicaService.listarPracticas();
    }
}
