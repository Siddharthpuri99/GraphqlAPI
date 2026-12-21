package com.GraphQlApi.GraphQlApi.controller;

import com.GraphQlApi.GraphQlApi.entities.User;
import com.GraphQlApi.GraphQlApi.services.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @MutationMapping
    public User createUser(@Argument String name,@Argument String email,@Argument String password,@Argument String phone){
        User user = new User();
        user.setName(name);
        user.setPhone(phone);
        user.setEmail(email);
        user.setPassword(password);
       return userService.createUser(user);


    }

    @QueryMapping(name="getAllUsers")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @QueryMapping(name="getUser")
    public User getUser(@Argument int userId) throws Exception {
        return userService.getUser(userId);
    }

    @MutationMapping(name="deleteUser")
    public boolean deleteUser(@Argument int userId) throws Exception {
        return userService.deleteUser(userId);
    }
}
