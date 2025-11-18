package pe.edu.idat.ms_profesores.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.idat.ms_profesores.remote.CursoServiceClient;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/profesores")
public class ProfesorController {
    private final CursoServiceClient cursoServiceClient;

    public ProfesorController(CursoServiceClient cursoServiceClient) {
        this.cursoServiceClient = cursoServiceClient;
    }

    @GetMapping("listado-cursos-profe")

    public ResponseEntity<List<String>>listadoCursos(){
        return ResponseEntity.ok(cursoServiceClient.ListarCursoController());
    }


    @GetMapping("/listar")
    public ResponseEntity<List<String>> listarProfesores(){
        List<String> profeList= new ArrayList<>();
        profeList.add("Paco");
        profeList.add("Yovana");
        profeList.add("Josue");
        profeList.add("Jairo");
        return ResponseEntity.ok(profeList);



    }

}
