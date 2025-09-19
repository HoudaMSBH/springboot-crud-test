package com.example.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class StageTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(StageTestApplication.class, args);
	}
 @GetMapping
     public String helloworld(){
        return "Helo world";
    }
}
