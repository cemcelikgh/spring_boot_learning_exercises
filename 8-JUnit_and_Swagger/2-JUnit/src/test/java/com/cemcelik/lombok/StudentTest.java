package com.cemcelik.lombok;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentTest {

  private Student student;

  @BeforeEach
  void setUp() {
    System.out.println("BeforeEach çalıştı.");

    student = new Student(1L, "Cem", 33);
  }

  @Test
  void testStudentName() {
    System.out.println("1. test çalıştı.");

    assertEquals("Cem", student.getName());
  }

  @Test
  void testStudentAge() {
    System.out.println("2. test çalıştı.");

    assertEquals(33, student.getAge());
  }

  @Test
  void testStudentAgeGreaterThan18() {
    System.out.println("3. test çalıştı.");

    assertTrue(student.getAge() > 18);
  }

  @Test
  void testStudentNotNull() {
    System.out.println("4. test çalıştı.");

    assertNotNull(student);
  }

  @AfterEach
  void tearDown() {
    System.out.println("AfterEach çalıştı.");

    student = null;
  }
}
