package com.arrows.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "jobs")
public class JobEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  private String department;
  private String location;
  private String type;
  private String status;
  private String summary;
  private int applications;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }

  public String getDepartment() { return department; }
  public void setDepartment(String department) { this.department = department; }

  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }

  public String getType() { return type; }
  public void setType(String type) { this.type = type; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }

  public int getApplications() { return applications; }
  public void setApplications(int applications) { this.applications = applications; }
}
