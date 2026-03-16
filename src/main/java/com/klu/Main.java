package com.klu;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        Student student1 = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injection: " + student1);

        Student student2 = (Student) context.getBean("studentSetter");
        System.out.println("Setter Injection: " + student2);
    }
}
