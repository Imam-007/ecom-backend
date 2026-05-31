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

    public List<User> fetchAllUsers() {
        return users;
    }

    public void addUser(User user) {
        user.setId(id++);
        users.add(user);
    }
}
