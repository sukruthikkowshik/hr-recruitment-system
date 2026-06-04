package com.fwc.hrai.controller;

import com.fwc.hrai.entity.Resume;
import com.fwc.hrai.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    @Autowired
    private ResumeRepository repository;

    @GetMapping
    public String test() {
        return "Resume Controller Working";
    }

    @PostMapping("/upload")
    public String uploadResume(
            @RequestParam("file") MultipartFile file,
            @RequestParam("candidateName") String candidateName) {

        try {

            String uploadDir = System.getProperty("user.dir")
                    + File.separator
                    + "uploads";

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = file.getOriginalFilename();

            Path filePath = uploadPath.resolve(fileName);

            Files.copy(
                    file.getInputStream(),
                    filePath,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            Resume resume = new Resume();
            resume.setCandidateName(candidateName);
            resume.setFileName(fileName);
            resume.setFilePath(filePath.toString());

            repository.save(resume);

            return "Resume uploaded successfully";

        } catch (Exception e) {

            e.printStackTrace();

            return "ERROR : " + e.getMessage();
        }
    }
}