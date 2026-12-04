package org.example.service;

import org.example.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<String, User> userDB;

    // Constructor to initialize the user database
    public UserService() {
        userDB = new HashMap<String, User>();
    }

    // Method to create a new user and add it to the database
    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    // Method to retrieve all users from the database
    public List<User> getAllUsers() {
        for(User user : userDB.values()) {
            System.out.println(user.getId() + " " + user.getName() + " " + user.getEmail() + " " + user.getMobile());
        }
        return userDB.values().stream().toList();
    }

    // Method to retrieve a user by their ID from the database
    public User getUserById(String id) {
        return userDB.getOrDefault(id, null);
    }

    // Method to update an existing user in the database
    public void updateUser(User existingUser) {
        userDB.put(existingUser.getId(), existingUser);
    }

    // Method to delete a user from the database
    public boolean deleteUser(String id) {
        return userDB.remove(id) != null;
    }


}
