package org.bits.firstrestproject.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {

    @PostMapping("/authenticate")
    public boolean authenticateUser(
            @RequestParam("userName") String userName,
            @RequestParam("password") String password) {
        if (userName.equals("dac") && password.equals("dac@123")) {
            return true;
        } else {
            return false;
        }
    }
}
