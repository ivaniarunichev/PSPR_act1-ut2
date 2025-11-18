package com.pspr.ejercicios_clase.controller;

import com.pspr.ejercicios_clase.model.Alumno;
import com.pspr.ejercicios_clase.service.AlumnoServices;
import com.pspr.ejercicios_clase.util.ConexionBD;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;
import java.util.List;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {
    private AlumnoServices alumnoServices;
    public AlumnoController() {
// TODO: Crear conexión manualmente (sin @Autowired)
        Connection conexion = ConexionBD.conectar();
        this.alumnoServices = new AlumnoServices(conexion);
    }
    // GET - Listar todos los alumnos
    @GetMapping
    public List<Alumno> listar() {
        System.out.println("GET - Listado de Alumnos");
        return alumnoServices.listarAlumnos();
    }
    // GET - Buscar Alumno por ID
    @GetMapping("/{id}")
    public Alumno buscarPorId(@PathVariable int id) {
        return alumnoServices.buscarPorId(id);
    }
    // POST - Insertar nuevo Alumno
    @PostMapping
    public String insertar(@RequestBody Alumno alumno) {
        alumnoServices.insertarAlumno(alumno);
        return "✅ Alumno creado correctamente.";
    }
    // PUT - Actualizar Alumno existente
    @PutMapping("/{id}")
    public String actualizar(@PathVariable int id, @RequestBody Alumno alumno) {
        alumno.setId_alumno(id);
        alumnoServices.actualizarAlumno(alumno);
        return "✅ Alumno actualizado correctamente.";
    }
    // DELETE - Eliminar Alumno
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        alumnoServices.eliminarAlumno(id);
        return "✅ Alumno eliminado correctamente.";
    }
}