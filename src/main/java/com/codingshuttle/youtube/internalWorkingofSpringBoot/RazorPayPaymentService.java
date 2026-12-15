package com.codingshuttle.youtube.internalWorkingofSpringBoot;

import org.springframework.stereotype.Component;


@Component
public class RazorPayPaymentService implements PaymentService{
	public String pay() {
		String payment = "RazorPay payment";
		System.out.print("Payment is from " + payment);
		return payment;
	}
}
