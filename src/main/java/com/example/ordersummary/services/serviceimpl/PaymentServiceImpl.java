package com.example.ordersummary.services.serviceimpl;

import com.example.ordersummary.entity.User;
import com.example.ordersummary.services.PaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentServiceImpl implements PaymentService {
    public boolean processPayment(User user, BigDecimal amount) {
        // simulate payment (always succeed for demo)
        return true;
    }
}