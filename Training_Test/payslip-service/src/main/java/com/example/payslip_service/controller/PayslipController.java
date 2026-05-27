package com.example.payslip_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.payslip_service.model.Payslip;
import com.example.payslip_service.service.PayslipService;

@Controller
public class PayslipController {

    @Autowired
    private PayslipService payslipService;

    @GetMapping("/")
    public String home(Model model) {

        Payslip payslip = payslipService.generatePayslip(1);

        model.addAttribute("payslip", payslip);

        return "payslip";
    }
}