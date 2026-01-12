package com.arrows.service;

import com.arrows.entity.JobEntity;
import com.arrows.model.JobRequest;
import com.arrows.repository.JobRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JobService {
  private final JobRepository jobRepository;

  public JobService(JobRepository jobRepository) {
    this.jobRepository = jobRepository;
  }

  public List<JobEntity> findAll() {
    return jobRepository.findAll();
  }

  @Transactional
  public JobEntity create(JobRequest request) {
    JobEntity job = new JobEntity();
    job.setTitle(request.getTitle());
    job.setDepartment(request.getDepartment());
    job.setLocation(request.getLocation());
    job.setType(request.getType());
    job.setStatus("Open");
    job.setSummary(request.getSummary());
    job.setApplications(0);
    return jobRepository.save(job);
  }
}
