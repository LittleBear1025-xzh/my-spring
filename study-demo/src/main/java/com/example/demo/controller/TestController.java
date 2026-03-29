
package com.example.demo.controller;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UserService;

@RestController
public class TestController {

    private final UserService userService;

    public TestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Long id) {
        userService.deleteUser(id);
        return "delete ok";
    }

    @GetMapping("/query")
    public String query(@RequestParam Long id) {
        userService.queryUser(id);
        return "query ok";
    }
}
