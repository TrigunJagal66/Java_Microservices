package com.example.attendance_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.attendance_service.model.Attendance;

@RestController
public class AttendanceController {

    @GetMapping("/attendance/{id}")
    public Attendance getAttendance(@PathVariable int id) {

        return new Attendance(id, 24);
    }
}