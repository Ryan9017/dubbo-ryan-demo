package com.ryan.dubbo.demo.dubbotripleclient;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
public class DubboTripleClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(DubboTripleClientApplication.class, args);
	}

}
