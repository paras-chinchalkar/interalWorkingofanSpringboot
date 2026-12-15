package com.codingshuttle.youtube.internalWorkingofSpringBoot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class InternalWorkingsSpringBootApplication implements com.codingshuttle.youtube.internalWorkingofSpringBoot.CommandLineRunner {

    public static void main(String[] args) {
		SpringApplication.run(InternalWorkingsSpringBootApplication.class, args);
	}

	private final RazorPayPaymentService paymentService;

	public InternalWorkingsSpringBootApplication(RazorPayPaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@Override

	public void run(String... args) throws Exception {
		String payment = paymentService.pay();
		System.out.print("Payment is done"+payment);

	}
}
