package com.ak.MiniLeetCodeBackend.Controller;

import com.ak.MiniLeetCodeBackend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.ak.MiniLeetCodeBackend.DTO.RegisterRequestDTO;
@RequestMapping("auth")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("register")
    public String UserReg(@RequestBody RegisterRequestDTO register) {
        userService.registerUser(register);
        return "Account Created !";
    }
}
