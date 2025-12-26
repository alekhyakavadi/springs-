package com.jspiders.spring.demo.runner;

import com.jspiders.spring.demo.lifecycledemo;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main2 {
    public static void main(String[] args) {
        System.out.println("prgm starts....");

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        lifecycledemo lifecycle=context.getBean("Lifecycle",lifecycledemo.class);
      lifecycle.usebean();
        System.out.println("prgm ends..");
    }
}
