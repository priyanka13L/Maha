package com.example.Rest_Template_order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RestTemplateOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestTemplateOrderApplication.class, args);
	}

}
