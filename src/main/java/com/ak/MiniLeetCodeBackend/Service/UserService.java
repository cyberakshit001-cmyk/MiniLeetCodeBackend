package com.ak.MiniLeetCodeBackend.Service;

import com.ak.MiniLeetCodeBackend.DTO.RegisterRequestDTO;
import com.ak.MiniLeetCodeBackend.Entity.Role;
import com.ak.MiniLeetCodeBackend.Entity.User;
import com.ak.MiniLeetCodeBackend.Repositories.UserRepo;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.Optional;

public class UserService {
    @Autowired
    UserRepo userRepo;

    public void registerUser(RegisterRequestDTO request) {

        User user = new User();

        user.setUserName(request.getUsername());

        user.setEmail(request.getEmail());

        user.setPassword(request.getPassword());

        user.setRole(Role.USER);

        userRepo.save(user);
    }
    }
