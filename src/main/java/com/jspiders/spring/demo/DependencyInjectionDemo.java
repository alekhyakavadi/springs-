package com.jspiders.spring.demo;

import com.jspiders.spring.demo.model.Employee;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DependencyInjectionDemo {
    public static void main(String[] args) {

        System.out.println("prgm starts....");

        ClassPathXmlApplicationContext context=
                new ClassPathXmlApplicationContext("beans.xml");

//ContactInfo contact = new ContactInfo();
//   Employee emp = context.getBean("employee",Employee.class);
        Employee emp=context.getBean("employee",Employee.class);
       System.out.println(emp.getContact());
        System.out.println(emp.getAddress());
        System.out.println(emp.getName());
        System.out.println(emp.getId());


        System.out.println("program ends....");

    }
}
