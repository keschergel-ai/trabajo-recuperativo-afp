package com.afp.ms_pension;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

// @EnableFeignClients activa el uso de FeignClient en este microservicio
// Sin esta anotación los FeignClients no funcionarían
@SpringBootApplication
@EnableFeignClients
public class MsPensionApplication {
	public static void main(String[] args) {
		SpringApplication.run(MsPensionApplication.class, args);
	}
}