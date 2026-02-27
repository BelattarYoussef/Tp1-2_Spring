package tp.spring1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import tp.spring1.service.BavardService;

@SpringBootApplication
@RestController
public class Spring1Application {

	@Autowired
	private BavardService bavardService;

	public static void main(String[] args) {
		SpringApplication.run(Spring1Application.class, args);
	}

	@GetMapping("/hello")
	public String hello() {
		return "Bonjour, monde";
	}

	@GetMapping("/blabla")
	public String blabla() {
		return bavardService.parler();
	}
}