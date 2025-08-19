package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}
	
//	Once you switch from hardcoded URLs to service discovery (via Eureka), you can replace:
//
//		properties
//		Copy
//		Edit
//		spring.cloud.gateway.routes[0].uri=lb://employee-service
//	for route configuration

}
