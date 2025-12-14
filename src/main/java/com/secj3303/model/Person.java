package com.secj3303.model;

public class Person {

    private String name;
    private int age;
    private double bmi;
    private String category;
    private String status;

    public Person(String name, int age, double bmi, String category, String status) {
        this.name = name;
        this.age = age;
        this.bmi = bmi;
        this.category = category;
        this.status = status;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getBmi() { return bmi; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setBmi(double bmi) {
        this.bmi = bmi;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
