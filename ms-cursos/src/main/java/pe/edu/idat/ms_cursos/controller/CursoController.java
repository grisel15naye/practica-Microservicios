package pe.edu.idat.ms_cursos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.ms_cursos.remote.AlumnoServiceClient;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/cursos")
public class CursoController {

    private final AlumnoServiceClient serviceAlumnoClient;

    public CursoController(AlumnoServiceClient serviceAlumnoClient) {
        this.serviceAlumnoClient = serviceAlumnoClient;
    }

    @GetMapping("listado-alumnos-curso")
    public ResponseEntity<List<String>>listadoAlumnos(){
        return ResponseEntity.ok(serviceAlumnoClient.ListarEstudiante());
    }

    @GetMapping("/listar")
    public ResponseEntity<List<String>> listarProfesores(){
        List<String> cursosList= new ArrayList<>();
        cursosList.add("matematica");
        cursosList.add("comunicacion");
        cursosList.add("Arte");
        cursosList.add("Civica");
        return ResponseEntity.ok(cursosList);

    }
}
