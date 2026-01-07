package com.ryan.dubbo.demo.dubbotripleserver;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
public class DubboTripleServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DubboTripleServerApplication.class, args);
	}

}
