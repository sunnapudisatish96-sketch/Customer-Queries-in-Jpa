package com.example2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CacheableProjecApplication {

	public static void main(String[] args) {
		SpringApplication.run(CacheableProjecApplication.class, args);
	}

}
