package com.example.redisCashing_MongoDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RedisCashingMongoDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisCashingMongoDbApplication.class, args);
	}

}
