package com.telusko.main;

import com.telusko.courses.ICourse;

public class Telusko {
    private ICourse course;

    public Telusko() {
    }

    public Telusko(ICourse course) {
        this.course = course;
    }

    public void setCourse(ICourse course) {
        this.course = course;
    }

    public void getRegistered(double amount) {
        course.getRegistered(amount);
        System.out.println("Successfully Register");
    }

}
