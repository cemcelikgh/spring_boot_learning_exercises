package com.cemcelik.lombok;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledExample {

  @Scheduled(cron = "00 25 18 * * *")
  public void showStudentsInfo() {

    System.out.println();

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

    System.out.println();

		// @AllArgsConstructor 
		Student student2 = new Student(2L, "Enes", 27);

		// @Getter 
		System.out.println("Enes'in id'si: " + student2.getId());
		System.out.println("Enes'in adı: " + student2.getName());
		System.out.println("Enes'in yaşı: " + student2.getAge());
  }
}
