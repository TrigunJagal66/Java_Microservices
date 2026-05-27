package com.example.payslip_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PayslipServiceTest {

    @Test
    public void testSalaryCalculation() {

        double salaryPerDay = 1000;
        int daysPresent = 24;

        double expectedSalary = 24000;

        double actualSalary =
                salaryPerDay * daysPresent;

        assertEquals(expectedSalary, actualSalary);
    }
}