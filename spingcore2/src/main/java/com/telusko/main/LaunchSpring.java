package com.telusko.main;

import com.telusko.repo.RepoLayer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaunchSpring
{
    public static void main(String[] args)
    {
        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");
        RepoLayer repo = container.getBean(RepoLayer.class);

    }
}
