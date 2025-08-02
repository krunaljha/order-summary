package com.example.ordersummary.services;

import com.example.ordersummary.entity.User;

import java.math.BigDecimal;

public interface PaymentService {

    boolean processPayment(User user, BigDecimal total);
}
