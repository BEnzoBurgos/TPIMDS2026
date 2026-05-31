package com.bodypainting.tpi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpiApplication {
	//para acceder a la consola de H2
	//http://localhost:8080/h2-console 
	//cambiar la url por jdbc:h2:mem:bodypainting
	public static void main(String[] args) {
		SpringApplication.run(TpiApplication.class, args);
	}

}
