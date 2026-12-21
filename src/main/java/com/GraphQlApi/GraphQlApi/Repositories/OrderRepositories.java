package com.GraphQlApi.GraphQlApi.Repositories;

import com.GraphQlApi.GraphQlApi.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepositories extends JpaRepository<Order,Integer> {

}
