package com.junjie.trymybatis.controller;

import com.junjie.trymybatis.model.User;
import com.junjie.trymybatis.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/get/{userId}")
    public ResponseEntity<User> findAll(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.findById(userId));
    }

    @PostMapping("/addUser")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.addUser(user));
    }

    @PostMapping("/findUser")
    public ResponseEntity<User> findUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.findUser(user));
    }
}
