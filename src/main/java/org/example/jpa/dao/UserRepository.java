package org.example.jpa.dao;

import org.example.jpa.model.User;
import java.util.List;

public interface UserRepository {
    void save(User user);
    List<User> findAll();
}
