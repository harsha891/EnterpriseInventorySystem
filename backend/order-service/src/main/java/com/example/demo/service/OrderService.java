package com.example.demo.service;

import com.example.demo.dto.PlaceOrderRequest;
import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final RestTemplate restTemplate;
    private final OrderRepository repo;

    public OrderService(RestTemplate restTemplate, OrderRepository repo) {
        this.restTemplate = restTemplate;
        this.repo = repo;
    }

    public List<Order> getAll() {
        return repo.findAll();
    }

    @Transactional
    public Order placeOrder(PlaceOrderRequest req) {

        Order order = new Order();
        order.setStatus("PENDING");
        order.setTotal(BigDecimal.ZERO);
        order = repo.save(order);

        try {
            String url = "http://localhost:8080/api/inventory/reserve?sku=" + req.getSku() + "&qty=" + req.getQty();
            restTemplate.postForObject(url, null, Void.class);

            order.setStatus("CONFIRMED");
        } catch (Exception ex) {
            order.setStatus("REJECTED");
        }

        return repo.save(order);
    }
}
