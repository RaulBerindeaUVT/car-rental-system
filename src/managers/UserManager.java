package managers;

import exceptions.InvalidInputException;
import java.util.ArrayList;

import data_objects.*;

public class UserManager {

    public ArrayList<User> users;

    public UserManager() {
        this.users = new ArrayList<>();
    }

    public void addUser(User user) throws InvalidInputException {
        for (User u : users) {
            if (u.email.equalsIgnoreCase(user.email)) {
                throw new InvalidInputException("A user with this email already exists!");
            }
        }
        users.add(user);
    }

    public User findUser(String email, String password) {
        for (User u : users) {
            if (u.email.equalsIgnoreCase(email) && u.password.equals(password)) {
                return u;
            }
        }
        return null;
    }
    public User getUserById(int id) {
        for (User u : users) {
            if (u.id == id) return u;
        }
        return null;
    }
}