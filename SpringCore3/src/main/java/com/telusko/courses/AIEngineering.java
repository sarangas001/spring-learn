package com.telusko.courses;

public class AIEngineering implements ICourse{

    public AIEngineering() {
        System.out.println("Spring create the AIEngineering Bean");
    }

    @Override
    public boolean getRegistered(double amount) {
        return true;
    }
}
