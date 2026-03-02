package service;

import model.User;
import repository.UserRepository;

public class AuthServiceImpl implements AuthService {

    private UserRepository repository;

    public AuthServiceImpl() {
        repository = new UserRepository();
    }

    @Override
    public boolean login(User user) {
        return repository.validateUser(user);
    }
}