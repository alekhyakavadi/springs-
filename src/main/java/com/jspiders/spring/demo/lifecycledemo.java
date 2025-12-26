package com.jspiders.spring.demo;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class lifecycledemo implements InitializingBean, BeanNameAware, DisposableBean {

        public lifecycledemo(){
            System.out.println("1.bean creation ");

        }
    @Override
    public void setBeanName(String name) {
        System.out.println("2.set bean name executed ");



    }
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("3.afterPropertiesSet");
    }
    public void  usebean(){
        System.out.println("4.bean utilisation ");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("5.bean destroyed");
    }

}


