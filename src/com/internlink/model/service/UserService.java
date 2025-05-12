package com.interlink.service;

import com.interlink.model.User;
import java.util.List;

public interface UserService {
    void saveUser(User user);
    List<User> getAllUsers();
    void updateAllUsers(List<User> users);
}
