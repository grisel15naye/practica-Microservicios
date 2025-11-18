package pe.edu.idat.ms_estudiantes.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.ms_estudiantes.remote.CursoServiceClient;
import pe.edu.idat.ms_estudiantes.remote.ProfeServiceClient;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/estudiante")
public class EstudiantesController {
    private final CursoServiceClient cursoServiceClient;
    private final ProfeServiceClient profeServiceClient;


    public EstudiantesController(CursoServiceClient cursoServiceClient, ProfeServiceClient profeServiceClient) {
        this.cursoServiceClient = cursoServiceClient;
        this.profeServiceClient = profeServiceClient;
    }

    @GetMapping("listado-cursos-estudiante")
    public ResponseEntity<List<String>>listadoCursos(){
        return ResponseEntity.ok(cursoServiceClient.ListarCursoController());
    }

    @GetMapping("listado-profesores-estudiante")
    public ResponseEntity<List<String>>listadoProfe(){
        return ResponseEntity.ok(profeServiceClient.ListarProfeController());
    }


    @GetMapping("/listar")
    public ResponseEntity<List<String>>listarAlumno(){
        List<String> estudianteList=new ArrayList<>();
        estudianteList.add("miguel");
        estudianteList.add("maria");
        estudianteList.add("Ana");
        estudianteList.add("Olga");
        return ResponseEntity.ok(estudianteList);

    }


}
