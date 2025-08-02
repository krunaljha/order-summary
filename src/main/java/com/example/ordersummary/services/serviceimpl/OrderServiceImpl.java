package com.example.ordersummary.services.serviceimpl;

import com.example.ordersummary.dtos.OrderRequest;
import com.example.ordersummary.dtos.OrderResponse;
import com.example.ordersummary.entity.Order;
import com.example.ordersummary.entity.OrderItem;
import com.example.ordersummary.entity.Product;
import com.example.ordersummary.entity.User;
import com.example.ordersummary.enums.OrderStatus;
import com.example.ordersummary.exceptions.InsufficientStockException;
import com.example.ordersummary.repository.OrderRepository;
import com.example.ordersummary.repository.ProductRepository;
import com.example.ordersummary.repository.UserRepository;
import com.example.ordersummary.services.OrderService;
import com.example.ordersummary.services.PaymentService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private ProductRepository productRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private PaymentService paymentService;


    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        order.setPlacedDatetime(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;
        Set<Long> seenProductIds = new HashSet<>();

        for (OrderRequest.Item it : request.getItems()) {
            if (it.getQuantity() == null || it.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than 0 for all items");
            }

            if (!seenProductIds.add(it.getProductId())) {
                throw new IllegalArgumentException("Duplicate productId: " + it.getProductId());
            }

            Product product = productRepo.findByIdForUpdate(it.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Product not found: " + it.getProductId()));

            if (product.getStockQuantity() < it.getQuantity()) {
                throw new InsufficientStockException("Product out of stock: " + product.getProductName());
            }

            product.setStockQuantity(product.getStockQuantity() - it.getQuantity());
            productRepo.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(it.getQuantity());
            orderItem.setUnitPrice(product.getPrice());

            order.getItems().add(orderItem);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(it.getQuantity())));
        }

        order.setTotalAmount(total);
        boolean paid = paymentService.processPayment(user, total);
        order.setStatus(paid ? OrderStatus.PAID : OrderStatus.FAILED);
        Order saved = orderRepo.save(order);

        return new OrderResponse(saved.getOrderId(), saved.getStatus(), paid ? "Success" : "Payment failed");
    }

}