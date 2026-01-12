package com.arrows.controller;

import com.arrows.entity.JobEntity;
import com.arrows.model.JobRequest;
import com.arrows.service.JobService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

  private final JobService jobService;

  public JobController(JobService jobService) {
    this.jobService = jobService;
  }

  @GetMapping
  public ResponseEntity<List<JobEntity>> all() {
    return ResponseEntity.ok(jobService.findAll());
  }

  @PostMapping
  public ResponseEntity<JobEntity> create(@Valid @RequestBody JobRequest request) {
    return ResponseEntity.ok(jobService.create(request));
  }
}
