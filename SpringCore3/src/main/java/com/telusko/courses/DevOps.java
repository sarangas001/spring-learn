package com.telusko.courses;

public class DevOps implements ICourse{

    public DevOps() {
        System.out.println("Spring create the DevOps Bean");
    }

    @Override
    public boolean getRegistered(double amount) {
        return true;
    }
}
