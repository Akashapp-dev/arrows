package com.arrows;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import com.arrows.service.JobService;
import com.arrows.service.UserService;
import com.arrows.model.JobRequest;

@SpringBootApplication
public class BackendApplication {
  private final JobService jobService;
  private final UserService userService;

  public BackendApplication(JobService jobService, UserService userService) {
    this.jobService = jobService;
    this.userService = userService;
  }

  public static void main(String[] args) {
    SpringApplication.run(BackendApplication.class, args);
  }

  // Seed a default user and sample jobs if empty
  @EventListener(ApplicationReadyEvent.class)
  public void seed() {
    userService.createIfNotExists("demo@arrows.com", "demo123");
    if (jobService.findAll().isEmpty()) {
      JobRequest a = new JobRequest();
      a.setTitle("Software Engineer");
      a.setDepartment("Technology");
      a.setLocation("Remote");
      a.setType("Full-time");
      a.setSummary("Build core platform features.");
      jobService.create(a);

      JobRequest b = new JobRequest();
      b.setTitle("UI/UX Designer");
      b.setDepartment("Design");
      b.setLocation("San Francisco");
      b.setType("Contract");
      b.setSummary("Craft intuitive product experiences.");
      jobService.create(b);
    }
  }
}
