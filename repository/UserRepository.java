package repository;

import java.util.HashMap;
import java.util.Map;
import model.User;

public class UserRepository {

    private Map<String, String> users = new HashMap<>();

    public UserRepository() {
        // Dummy database data
        users.put("admin", "1234");
        users.put("saurabh", "pass");
    }

    public boolean validateUser(User user) {

        String storedPassword =
                users.get(user.getUserName());

        return storedPassword != null &&
               storedPassword.equals(user.getPassword());
    }
}