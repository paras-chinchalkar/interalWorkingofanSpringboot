package com.codingshuttle.youtube.internalWorkingofSpringBoot;


//@Component
@Service

@RestController;

public class StripePaymentService implements PaymentService{
    @Override
    public String pay() {
        String payment="Stripe payment service";
        System.out.print("Paying from ..."+payment);
        return payment;


    }
}