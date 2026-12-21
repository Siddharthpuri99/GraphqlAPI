package com.GraphQlApi.GraphQlApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="orders")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private String orderDetails;
    private String address;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    private int price;
}
