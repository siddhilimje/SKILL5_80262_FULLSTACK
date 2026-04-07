package com.example.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Madhav";
    private String gender = "Male";

    @Autowired
    private Certification certification;

    @Override
    public String toString() {
        return "Student [ID=" + id +
                ", Name=" + name +
                ", Gender=" + gender +
                ", " + certification + "]";
    }
}
