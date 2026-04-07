package com.springboot.design.C_service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.design.A_interface.InterfacePaymentStrategy;

@Service
public class ServicePayment
{
	@Autowired
    private Map<String, InterfacePaymentStrategy> strategies;

    public void processPayment(String type, double amount)
    {
    	InterfacePaymentStrategy strategy = strategies.get(type);

        if (strategy == null)
        {
            throw new RuntimeException("Invalid payment type");
        }

        strategy.pay(amount);
    }
}
