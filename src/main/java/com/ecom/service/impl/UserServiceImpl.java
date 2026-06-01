package com.ecom.service.impl;

import com.ecom.entities.User;
import com.ecom.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private List<User> users = new ArrayList<>();
    private Long id = 1L;

    @Override
    public List<User> fetchAllUsers() {
        return users;
    }

    @Override
    public void addUser(User user) {
        user.setId(id++);
        users.add(user);
    }

    @Override
    public User fetchUserById(Long id) {
        for(User user : users){
            if(user.getId().equals(id)){
                return user;
            }
        }
        return null;
    }
}
