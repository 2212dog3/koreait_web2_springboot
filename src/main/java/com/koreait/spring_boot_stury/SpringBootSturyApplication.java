package com.koreait.spring_boot_stury;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootSturyApplication {
	// 스프링부트 서버 진입점
	// 유일하게 main이 선언된 곳
	public static void main(String[] args) {
		SpringApplication.run(SpringBootSturyApplication.class, args);
	}

}
