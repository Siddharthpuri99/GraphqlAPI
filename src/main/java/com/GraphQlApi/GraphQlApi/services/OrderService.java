package com.GraphQlApi.GraphQlApi.services;

import com.GraphQlApi.GraphQlApi.Repositories.OrderRepositories;
import com.GraphQlApi.GraphQlApi.entities.Order;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private OrderRepositories orderRepositories;

    public OrderService(OrderRepositories orderRepositories) {
        this.orderRepositories = orderRepositories;
    }

    public Order createOrder(Order order){
        return orderRepositories.save(order);
    }
    public List<Order> getAllOrder(){
        return orderRepositories.findAll();
    }

    public Order getOrder(int orderId) throws Exception {
        return orderRepositories.findById(orderId).orElseThrow(Exception::new);
    }

    public boolean deleteOrder(int orderId) throws Exception {
        Order order = orderRepositories.findById(orderId).orElseThrow(Exception::new);
        orderRepositories.delete(order);
        return true;
    }
}
