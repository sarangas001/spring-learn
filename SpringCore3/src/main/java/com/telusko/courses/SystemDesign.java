package com.telusko.courses;

public class SystemDesign implements ICourse{

    public SystemDesign() {
        System.out.println("Spring create the System design Bean");
    }

    @Override
    public boolean getRegistered(double amount) {
        return true;
    }
}
