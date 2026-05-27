package com.example.employee_service.model;

public class Employee {

    private int id;
    private String name;
    private double salaryPerDay;

    public Employee() {
    }

    public Employee(int id, String name, double salaryPerDay) {
        this.id = id;
        this.name = name;
        this.salaryPerDay = salaryPerDay;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalaryPerDay() {
        return salaryPerDay;
    }

    public void setSalaryPerDay(double salaryPerDay) {
        this.salaryPerDay = salaryPerDay;
    }
}