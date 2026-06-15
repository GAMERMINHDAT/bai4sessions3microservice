package com.example.order_records.service;

import com.example.order_records.dto.OrderRequest;
import com.example.order_records.entity.Order;
import com.example.order_records.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductClientService productClientService;

    public Order createOrder(OrderRequest request) {
        Double productPrice = productClientService.getProductPrice(request.getProductId());
        Double totalAmount = productPrice * request.getQuantity();

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setTotalAmount(totalAmount);
        order.setOrderDate(LocalDateTime.now());

        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }
}