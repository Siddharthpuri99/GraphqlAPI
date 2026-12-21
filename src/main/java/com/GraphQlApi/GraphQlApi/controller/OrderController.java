package com.GraphQlApi.GraphQlApi.controller;

import com.GraphQlApi.GraphQlApi.Repositories.OrderRepositories;
import com.GraphQlApi.GraphQlApi.Repositories.UserRepositories;
import com.GraphQlApi.GraphQlApi.entities.Order;
import com.GraphQlApi.GraphQlApi.entities.User;
import com.GraphQlApi.GraphQlApi.services.OrderService;
import com.GraphQlApi.GraphQlApi.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private OrderService orderService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    private UserService userService;

    @MutationMapping(name="createOrder")
    public Order createOrder(@Argument String orderDetails,@Argument String address,@Argument int price,@Argument int userId) throws Exception {
        Order order = new Order();
        User user = userService.getUser(userId);
        order.setAddress(address);
        order.setOrderDetails(orderDetails);
        order.setPrice(price);
        order.setUser(user);
        return orderService.createOrder(order);
    }

    @QueryMapping(name="getAllOrder")
    public List<Order> getAllOrder(){
        return orderService.getAllOrder();
    }

    @QueryMapping(name="getOrder")
    public Order getOrder(@Argument int orderId) throws Exception {
        return orderService.getOrder(orderId);
    }


    @MutationMapping(name="deleteOrder")
   public boolean deleteOrder(@Argument  int orderId) throws  Exception{
        return orderService.deleteOrder(orderId);
   }
}
