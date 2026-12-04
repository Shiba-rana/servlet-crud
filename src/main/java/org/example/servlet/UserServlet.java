package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    // Create an instance of UserService to handle user-related operations
    private UserService userService = new UserService();


    // Handle POST request
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle POST request
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id == null || name == null || email == null || mobile == null) {
            // Handle invalid input
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"Missing required parameters\"}"
            );
        }

        User user = new User(id, name, email, mobile);
        User createUser = userService.createUser(user);

        // return json response
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\"message\": \"User created successfully\"}"
        );

    }

    // Handle GET request
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle GET request
        String idParam = request.getParameter("id");

        if(idParam == null) {
            List<User> users = userService.getAllUsers();
            //return users
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(
                    userToJson(users)
            );
            return;
        }
        Integer id = Integer.parseInt(idParam);

        User userRes = userService.getUserById(String.valueOf(id));

        if(userRes == null) {
            //return user not found
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"User not found\"}"
            );
        }

        //return user;
        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                userToJson(userRes)
        );
    }

    // Handle PUT request
    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        // Check if the id parameter is provided
        if(idParam == null || name == null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"Missing required parameters\"}"
            );
            return;
        }

        // Parse the id parameter to an Integer
        Integer id = Integer.parseInt(idParam);
        User existingUser = userService.getUserById(String.valueOf(id));

        // Check if the user exists
        if(existingUser == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"User not found\"}"
            );
            return;
        }

        // Update the user details
        existingUser.setName(name);
        existingUser.setEmail(email);
        existingUser.setMobile(mobile);
        userService.updateUser(existingUser);


    }

    // Handle DELETE request
    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle DELETE request
        String idParam = request.getParameter("id");

        // Check if the id parameter is provided
        if (idParam == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"Missing required parameters\"}"
            );
            return;
        }

        // Parse the id parameter to an Integer
        Integer id = Integer.parseInt(idParam);
        boolean deleted = userService.deleteUser(String.valueOf(id));

        // Check if the user was deleted successfully
        if (!deleted) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"User not found\"}"
            );
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\"message\": \"User deleted successfully\"}"
        );
    }

    // Convert a single user to JSON format
    private String userToJson(User user) {
        return "{\"message\": \"User retrieved successfully\", " +
                "\"id\": " + user.getId() + ", " +
                "\"name\": \"" + user.getName() + "\", " +
                "\"email\": \"" + user.getEmail() + "\", " +
                "\"mobile\": \"" + user.getMobile() + "\"}";
    }

    // Convert a list of users to JSON format
    private String userToJson(List<User> users) {
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("{\"message\": \"Users retrieved successfully\", " +
                "\"users\": [");

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            jsonBuilder.append("{")
                    .append("\"id\": ").append(user.getId()).append(", ")
                    .append("\"name\": \"").append(user.getName()).append("\", ")
                    .append("\"email\": \"").append(user.getEmail()).append("\", ")
                    .append("\"mobile\": \"").append(user.getMobile()).append("\"")
                    .append("}");

            if (i < users.size() - 1) {
                jsonBuilder.append(", ");
            }
        }

        jsonBuilder.append("]}");
        return jsonBuilder.toString();
    }
}