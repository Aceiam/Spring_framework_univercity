package com.example.crud_app.controller;

import com.example.crud_app.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {

    private Map<Long, User> users = new HashMap<>();
    private AtomicLong counter = new AtomicLong();

    @PostMapping
    public User create(@RequestBody User user) {
        long id = counter.incrementAndGet();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    @GetMapping
    public Collection<User> getAll() {
        return users.values();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return users.get(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        users.put(id, user);
        return user;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        users.remove(id);
    }
}
