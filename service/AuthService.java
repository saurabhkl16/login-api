package service;

import model.User;

public interface AuthService {

    boolean login(User user);
}