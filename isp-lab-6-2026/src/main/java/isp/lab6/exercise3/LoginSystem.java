package isp.lab6.exercise3;

import java.util.HashSet;
import java.util.Set;

public class LoginSystem {
    private final Set<User> users;
    private final OnlineStore store;

    public LoginSystem(OnlineStore store) {
        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null");
        }
        this.users = new HashSet<>();
        this.store = store;
    }

    public boolean register(String username, String password) {
        return users.add(new User(username, password));
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.hasPassword(password)) {
                store.addSession(username);
                return true;
            }
        }
        return false;
    }

    public boolean logout(String username) {
        store.removeSession(username);
        return true;
    }
}

