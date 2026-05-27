package com.example.payslip_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.payslip_service.model.Attendance;
import com.example.payslip_service.model.Employee;
import com.example.payslip_service.model.Payslip;

@Service
public class PayslipService {

    private RestTemplate restTemplate = new RestTemplate();

    public Payslip generatePayslip(int id) {

        Employee employee = restTemplate.getForObject(
                "http://localhost:8081/employee/" + id,
                Employee.class);

        Attendance attendance = restTemplate.getForObject(
                "http://localhost:8082/attendance/" + id,
                Attendance.class);

        double salary =
                employee.getSalaryPerDay() * attendance.getDaysPresent();

        return new Payslip(
                employee.getName(),
                attendance.getDaysPresent(),
                salary);
    }
}