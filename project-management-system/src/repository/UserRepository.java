package repository;

import domain.User;
import java.util.List;

public interface UserRepository {
    void add(User user);
    User findById(int id);
    List<User> findAll();
    void update(User user);
    void delete(int id);
}
