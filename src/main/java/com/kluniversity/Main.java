package com.kluniversity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);

        System.out.println("=== Spring Autowiring Demo ===");
        System.out.println("Student ID     : " + student.getStudentId());
        System.out.println("Name           : " + student.getName());
        System.out.println("Course         : " + student.getCourse());
        System.out.println("Year           : " + student.getYear());
        System.out.println("Certification  : " + student.getCertification());
        System.out.println("Full Details   : " + student);

        ((AnnotationConfigApplicationContext) context).close();
    }
}