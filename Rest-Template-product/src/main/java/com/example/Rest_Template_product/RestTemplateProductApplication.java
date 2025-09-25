package com.example.Rest_Template_product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RestTemplateProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestTemplateProductApplication.class, args);
	}

}
