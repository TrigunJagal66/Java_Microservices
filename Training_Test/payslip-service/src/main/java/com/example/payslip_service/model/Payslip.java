package com.example.payslip_service.model;

public class Payslip {

    private String employeeName;
    private int daysPresent;
    private double totalSalary;

    public Payslip() {
    }

    public Payslip(String employeeName, int daysPresent, double totalSalary) {
        this.employeeName = employeeName;
        this.daysPresent = daysPresent;
        this.totalSalary = totalSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    public double getTotalSalary() {
        return totalSalary;
    }
}