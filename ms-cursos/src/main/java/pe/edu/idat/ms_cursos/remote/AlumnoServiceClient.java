package pe.edu.idat.ms_cursos.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient("ms-estudiantes")
public interface AlumnoServiceClient {
    @GetMapping("api/estudiante/listar")
    List<String>ListarEstudiante();


}
