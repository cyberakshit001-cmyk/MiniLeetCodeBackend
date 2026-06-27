package com.ak.MiniLeetCodeBackend.Service;

import com.ak.MiniLeetCodeBackend.Entity.Problem;
import com.ak.MiniLeetCodeBackend.Repositories.ProblemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class ProblemService {
    @Autowired
    ProblemRepo problemRepo;

    public void addProblem(List<Problem> problems){
        problemRepo.saveAll(problems);

    }
    public List<Problem> getProblems() {
        return problemRepo.findAll();
    }


    public Optional<Problem> getProblemById(Integer id) {
        return problemRepo.findById(id);
    }

    public void deleteProblem(Integer id){
        problemRepo.deleteById(id);
    }
    public void updateProblem(Integer id,Problem updatedProblem){

        Problem problem = problemRepo.findById(id).orElseThrow();
        problem.setTitle(updatedProblem.getTitle());
        problem.setDescription(updatedProblem.getDescription());
        problem.setDifficulty(updatedProblem.getDifficulty());
        problem.setExpectedOutput(updatedProblem.getExpectedOutput());

        problemRepo.save(problem);
    }
}
