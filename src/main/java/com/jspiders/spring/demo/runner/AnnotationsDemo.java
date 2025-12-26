package com.jspiders.spring.demo.runner;

import com.jspiders.spring.Appconfig;
import com.jspiders.spring.demo.Sample;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationsDemo {
    public static void main(String[] args) {
        System.out.println("prgm starts...");
        AnnotationConfigApplicationContext context =new AnnotationConfigApplicationContext(Appconfig.class);
        Sample s1=context.getBean("sample",Sample.class);
        s1.showvalue();
        s1.increment();
        s1.showvalue();

        System.out.println("prgm ends ");
    }

}
