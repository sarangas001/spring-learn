package com.telusko.main;

public class Password {
    private String pass;

    static{
        System.out.println("Spring loading the password bean");
    }

    public Password() {

    }

    public Password(String pass) {
        this.pass = pass;
    }



}
