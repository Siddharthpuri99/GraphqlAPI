package com.GraphQlApi.GraphQlApi.services;

import com.GraphQlApi.GraphQlApi.Repositories.UserRepositories;
import com.GraphQlApi.GraphQlApi.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepositories userRepositories;

    public UserService(UserRepositories userRepositories) {
        this.userRepositories = userRepositories;
    }

    public User createUser(User user){
        return userRepositories.save(user);
    }
    public List<User> getAllUsers(){
        return userRepositories.findAll();
    }

    public User getUser(int userId) throws Exception {
        return userRepositories.findById(userId).orElseThrow(Exception::new);
    }
    public User updateUser(int userId,User user) throws Exception {
        User existedUser = userRepositories.findById(userId).orElseThrow(Exception::new);
        existedUser.setName(user.getName());
        existedUser.setEmail(user.getEmail());
        existedUser.setPhone(user.getPhone());
        return userRepositories.save(existedUser);

    }
    public boolean deleteUser(int id) throws Exception {
        User user = userRepositories.findById(id).orElseThrow(Exception::new);
        userRepositories.delete(user);
        return true;
    }
}
