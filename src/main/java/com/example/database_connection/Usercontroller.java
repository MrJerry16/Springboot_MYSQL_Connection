package com.example.database_connection;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class Usercontroller {
    private final UserRepo repo;

    public Usercontroller(UserRepo repo) {
        this.repo = repo;
    }

    @GetMapping("/test")
    public String testingget() {
        return "Backend is Working";

    }

    @GetMapping("/users")
    public List<User> getusers() {

        return repo.findAll();
    }

    @PostMapping("/users")
    public User adduseer(@RequestBody User user) {
        return repo.save(user);
    }

}
