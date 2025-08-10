package com.example.inventory_sales_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class InventorySalesAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventorySalesAppApplication.class, args);
	}

	@RestController
	public class HelloController {

		@GetMapping("/api/hello")
		public String sayHello() {
			return "Hello World!";
		}
	}
}
