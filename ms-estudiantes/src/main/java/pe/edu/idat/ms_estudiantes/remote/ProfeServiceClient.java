package pe.edu.idat.ms_estudiantes.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
@FeignClient("ms-profesores")
public interface ProfeServiceClient {
    @GetMapping("api/profesores/listar")
    List<String> ListarProfeController();
}
