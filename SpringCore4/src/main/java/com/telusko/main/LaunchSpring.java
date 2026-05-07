package com.telusko.main;

import com.telusko.service.ServiceLayer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;


public class LaunchSpring {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");

        container.getBean(Password.class);

    }
}
