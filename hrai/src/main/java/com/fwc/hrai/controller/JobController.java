package com.fwc.hrai.controller;

import com.fwc.hrai.entity.Job;
import com.fwc.hrai.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobRepository repository;

    @GetMapping
    public List<Job> getAllJobs() {
        return repository.findAll();
    }

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return repository.save(job);
    }
}