package pe.edu.idat.eureka_server_universidad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerUniversidadApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerUniversidadApplication.class, args);
	}

}
