package com.example.autowire;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 201;
    private String name = "Spring Professional";
    private String dateOfCompletion = "2026-02-12";

    @Override
    public String toString() {
        return "Certification [ID=" + id +
                ", Name=" + name +
                ", Date=" + dateOfCompletion + "]";
    }
}
