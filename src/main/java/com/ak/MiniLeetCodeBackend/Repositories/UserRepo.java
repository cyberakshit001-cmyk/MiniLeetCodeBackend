package com.ak.MiniLeetCodeBackend.Repositories;

import com.ak.MiniLeetCodeBackend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
}
