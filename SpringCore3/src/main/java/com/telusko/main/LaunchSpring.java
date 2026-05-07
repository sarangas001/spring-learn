package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaunchSpring {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");
        Telusko bean = container.getBean(Telusko.class);
        bean.getRegistered(33.99);
    }
}
