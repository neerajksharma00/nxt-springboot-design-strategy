package com.springboot.design.B_impl;

import org.springframework.stereotype.Component;

import com.springboot.design.A_interface.InterfacePaymentStrategy;

@Component("card")
public class ImplUpiPayment implements InterfacePaymentStrategy
{
	@Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " using Card");
    }
}
