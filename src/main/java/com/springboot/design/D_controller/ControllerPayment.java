package com.springboot.design.D_controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.design.C_service.ServicePayment;

@RestController
@RequestMapping("/payment")
public class ControllerPayment
{
	@Autowired
    private ServicePayment paymentService;
	
	@GetMapping
    public String pay(@RequestParam String type,@RequestParam double amount)
    {
        paymentService.processPayment(type, amount);
        return "Payment Successful";
    }
}
