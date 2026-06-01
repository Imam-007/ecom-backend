package com.ecom.service;

import com.ecom.entities.User;

import java.util.List;

public interface UserService {
    public List<User> fetchAllUsers();

    public void addUser(User user);

    public User fetchUserById(Long id);
}
