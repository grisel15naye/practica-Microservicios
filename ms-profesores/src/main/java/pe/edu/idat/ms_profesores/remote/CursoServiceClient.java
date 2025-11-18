package pe.edu.idat.ms_profesores.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient("ms-cursos")
public interface CursoServiceClient {
    @GetMapping("api/cursos/listar")
    List<String> ListarCursoController();

}
