package com.kluniversity;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = 101;
        this.name = "AWS Cloud Practitioner";
        this.dateOfCompletion = "2024-12-15";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDateOfCompletion() { return dateOfCompletion; }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
               ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}