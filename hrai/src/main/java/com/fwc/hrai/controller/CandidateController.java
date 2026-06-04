package com.fwc.hrai.controller;

import com.fwc.hrai.entity.Candidate;
import com.fwc.hrai.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateRepository repository;

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return repository.findAll();
    }

    @PostMapping
    public Candidate addCandidate(
            @RequestBody Candidate candidate) {
        return repository.save(candidate);
    }
}