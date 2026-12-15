package CentroMedico.MicroCompReceta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class MicroCompRecetaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroCompRecetaApplication.class, args);
	}
        @Bean
        @LoadBalanced
        public RestTemplate rt(){
            return new RestTemplate();
        }

}
