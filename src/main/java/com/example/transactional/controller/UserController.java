package com.example.transactional.controller;

import com.example.transactional.entity.User;
import com.example.transactional.entity.UserTransaction;
import com.example.transactional.service.IUserService;
import com.example.transactional.service.TranscationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private IUserService userService;

    @Autowired
    private TranscationService transcationService;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PostMapping("make/transaction")
    public UserTransaction makeTransaction(@RequestBody UserTransaction userTransaction) {
        return transcationService.Create(
                userTransaction.getFromUser().getId(),
                userTransaction.getToUser().getId(),
                userTransaction.getAmount()
        );
    }

    @GetMapping("{id}")
    public User getUser(@PathVariable int id) {
        return userService.getUser(id);
    }

    @GetMapping("transaction/{id}")
    public UserTransaction getTransaction(@PathVariable int id) {
        return transcationService.Get(id);
    }
}
