package org.example.service;

import org.example.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<String, User> userDB;

    public UserService() {
        userDB = new HashMap<String, User>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers() {
        for(User user : userDB.values()) {
            System.out.println(user.getId() + " " + user.getName() + " " + user.getEmail() + " " + user.getMobile());
        }
        return userDB.values().stream().toList();
    }

    public User getUserById(String id) {
        return userDB.getOrDefault(id, null);
    }
}
