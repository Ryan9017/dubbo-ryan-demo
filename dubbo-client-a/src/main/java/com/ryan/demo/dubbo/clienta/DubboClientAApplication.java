package com.ryan.demo.dubbo.clienta;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
public class DubboClientAApplication {

	public static void main(String[] args) {
		SpringApplication.run(DubboClientAApplication.class, args);
	}

}
