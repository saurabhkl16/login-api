package controller;

import model.User;
import service.AuthService;
import service.AuthServiceImpl;

public class LoginController {

    private AuthService authService;

    public LoginController() {
        authService = new AuthServiceImpl();
    }

    public void login(String username, String password) {

        User user = new User(username, password);

        boolean result = authService.login(user);

        if (result) {
            System.out.println("✅ Login Successful");
        } else {
            System.out.println("❌ Invalid Credentials");
        }
    }
}