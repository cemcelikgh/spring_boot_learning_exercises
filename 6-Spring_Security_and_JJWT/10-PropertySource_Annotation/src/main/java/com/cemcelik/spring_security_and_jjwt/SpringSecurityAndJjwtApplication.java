package com.cemcelik.spring_security_and_jjwt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:jwt.properties")
public class SpringSecurityAndJjwtApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityAndJjwtApplication.class, args);
	}

}
