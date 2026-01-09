package com.ryan.demo.dubbo.servera;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
public class DubboServerAApplication {

	public static void main(String[] args) {
		SpringApplication.run(DubboServerAApplication.class, args);
	}

}
