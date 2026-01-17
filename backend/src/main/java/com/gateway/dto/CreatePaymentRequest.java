package com.gateway.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreatePaymentRequest {

    @NotNull
    private String orderId;       // matches request.getOrderId()

    @NotNull
    @Positive
    private Long amount;

    @NotNull
    private String currency;

    @NotNull
    private String merchantId;

    @NotNull
    private String method;        // "upi" or "card"

    private String vpa;           // required if method = "upi"

    private String cardNumber;    // required if method = "card"
    private String cardExpiry;
    private String cardCvv;

    private String description;
}
