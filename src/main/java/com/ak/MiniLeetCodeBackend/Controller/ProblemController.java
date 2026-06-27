package com.ak.MiniLeetCodeBackend.Controller;

import com.ak.MiniLeetCodeBackend.Entity.Problem;
import com.ak.MiniLeetCodeBackend.Service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("problem")
public class ProblemController {
    @Autowired
    ProblemService problemService;
    @PostMapping("addProblems")
    public ResponseEntity<String> addProblem(@RequestBody List<Problem> problems){
        problemService.addProblem(problems);
        return ResponseEntity.ok("Problem Added Successfully!!");
    }

    @GetMapping("getProblems")
    public List<Problem> getProblems(){
        return problemService.getProblems();
    }

    @GetMapping("getProblem/{id}")
    public Optional<Problem> getProblemById(@PathVariable Integer id) {
        return problemService.getProblemById(id);
    }
    @DeleteMapping("deleteProblem/{id}")
    public ResponseEntity<String> deleteProblem(@PathVariable Integer id){
        problemService.deleteProblem(id);
        return ResponseEntity.ok(" Mentioned problem deleted successfully!!");
    }
    @PutMapping("updateProblem/{id}")
    public ResponseEntity<String> deleteProblem(@PathVariable Integer id,@RequestBody Problem updatedProblem){
        problemService.updateProblem(id,updatedProblem);
        return ResponseEntity.ok("Mentioned problem updated successfully!!");
    }
    
}
