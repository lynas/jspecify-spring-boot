package com.lynas.jspecify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class JspecifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(JspecifyApplication.class, args);
	}


}


@RestController
class TestController {


	@GetMapping("/test")
	public String test() {
		var data = test2();
		System.out.println(data);
		return "test";
	}

	public String test2() {
		return null;
	}
}