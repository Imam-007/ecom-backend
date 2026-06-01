package com.ecom.service;

import com.ecom.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    public List<User> fetchAllUsers();

    public void addUser(User user);

    public Optional<User> fetchUserById(Long id);

    public boolean updateUser(Long id, User user);
}
