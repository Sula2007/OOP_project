package service;

import domain.User;
import domain.UserRole;
import repository.UserRepository;
import java.util.List;

public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(int id, String name, String email, UserRole role) {
        User user = new User(id, name, email, role);
        userRepository.add(user);
        System.out.println("✓ User created: " + name + " (" + role + ")");
    }

    public void updateUserRole(int userId, UserRole newRole) {
        User user = userRepository.findById(userId);
        if (user != null) {
            user.setRole(newRole);
            userRepository.update(user);
            System.out.println("✓ User role updated: " + user.getName() + " -> " + newRole);
        }
    }

    public User getUser(int userId) {
        return userRepository.findById(userId);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void displayAllUsers() {
        List<User> users = userRepository.findAll();
        System.out.println("\n========== ALL USERS ==========");
        if (users.isEmpty()) {
            System.out.println("No users found");
        } else {
            for (User user : users) {
                System.out.println(user);
            }
        }
        System.out.println("================================\n");
    }
}
