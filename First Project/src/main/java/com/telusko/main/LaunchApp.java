package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaunchApp
{
    public static void main(String[] args)
    {

        // To start spring
        // BeanFACTORY
        //APLICATION COONTEXT
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");


    }
}
