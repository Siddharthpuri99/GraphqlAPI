package com.GraphQlApi.GraphQlApi.Repositories;

import com.GraphQlApi.GraphQlApi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositories extends JpaRepository<User,Integer> {
}
