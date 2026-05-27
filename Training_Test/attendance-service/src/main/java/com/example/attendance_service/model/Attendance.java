package com.example.attendance_service.model;

public class Attendance {

    private int employeeId;
    private int daysPresent;

    public Attendance() {
    }

    public Attendance(int employeeId, int daysPresent) {
        this.employeeId = employeeId;
        this.daysPresent = daysPresent;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    public void setDaysPresent(int daysPresent) {
        this.daysPresent = daysPresent;
    }
}