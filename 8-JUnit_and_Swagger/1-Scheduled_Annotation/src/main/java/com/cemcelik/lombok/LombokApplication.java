package com.cemcelik.lombok;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LombokApplication {

	public static void main(String[] args) {

		SpringApplication.run(LombokApplication.class, args);

		// @NoArgsConstructor 
		Student student1 = new Student();

		// @Setter 
		student1.setId(1L);
		student1.setName("Cem");
		student1.setAge(33);

		// @Getter 
		System.out.println("Cem'in id'si: " + student1.getId());
		System.out.println("Cem'in adı: " + student1.getName());
		System.out.println("Cem'in yaşı: " + student1.getAge());

		// @AllArgsConstructor 
		Student student2 = new Student(2L, "Enes", 27);

		// @Getter 
		System.out.println("Enes'in id'si: " + student2.getId());
		System.out.println("Enes'in adı: " + student2.getName());
		System.out.println("Enes'in yaşı: " + student2.getAge());

	}

}
