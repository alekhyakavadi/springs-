package com.jspiders.spring.demo.runner;

import com.jspiders.spring.demo.Sample;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("program starts!");

        ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
        Sample s1=context.getBean("Sample", Sample.class);

//       Sample s1= new Sample();
        s1.showvalue();

        s1.increment();
        s1.showvalue();

        s1.decrement();
        s1.showvalue();
        System.out.println("program ends ");


//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//
//        }

    }
}