package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = 1;
        this.name = "Java Certification";
        this.dateOfCompletion = "2026";
    }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
               ", date=" + dateOfCompletion + "]";
    }
}