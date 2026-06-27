package com.ak.MiniLeetCodeBackend.Repositories;

import com.ak.MiniLeetCodeBackend.Entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProblemRepo extends JpaRepository<Problem,Integer> {


}
