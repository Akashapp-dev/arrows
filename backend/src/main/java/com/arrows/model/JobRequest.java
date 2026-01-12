package com.arrows.model;

import jakarta.validation.constraints.NotBlank;

public class JobRequest {
  @NotBlank
  private String title;
  @NotBlank
  private String department;
  @NotBlank
  private String location;
  @NotBlank
  private String type;
  private String summary;

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }

  public String getDepartment() { return department; }
  public void setDepartment(String department) { this.department = department; }

  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }

  public String getType() { return type; }
  public void setType(String type) { this.type = type; }

  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }
}
