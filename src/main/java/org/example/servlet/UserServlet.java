package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();


    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) {
        // Handle POST request
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id == null || name == null || email == null || mobile == null) {
            // Handle invalid input

        }

        User user = new User(id, name, email, mobile);
        User createUser = userService.createUser(user);

        // return json response

    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) {
        // Handle GET request
        String idParam = request.getParameter("id");

        if(idParam == null) {
            List<User> users = userService.getAllUsers();
            //return users
        }
        Integer id = Integer.parseInt(idParam);

        User user = userService.getUserById(String.valueOf(id));

        if(user == null) {
            //return user not found
        }

        //return user;
    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) {

    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) {

    }
}
