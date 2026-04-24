package org.example.jpa.service;

import org.example.jpa.dao.UserRepository;
import org.example.jpa.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public void createUser(String name, String email) {
        repo.save(new User(name, email));
    }

    public List<User> getUsers() {
        return repo.findAll();
    }
}
