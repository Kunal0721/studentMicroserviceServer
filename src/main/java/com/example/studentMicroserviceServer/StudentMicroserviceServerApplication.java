package com.example.studentMicroserviceServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class StudentMicroserviceServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentMicroserviceServerApplication.class, args);
	}

}

