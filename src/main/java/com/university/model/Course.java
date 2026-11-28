package com.university.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity @Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) @NotBlank private String code;
 @Column(nullable=false) @NotBlank private String name;
 @Column(length=1000) private String description;
 @NotBlank private String department;
 private Integer semester;
 @Min(1) @Max(6) private Integer credits;
 private String facultyName;
 @Min(1) private Integer capacity;
 private Integer availableSeats;
 private boolean active=true;
 public Course(){}
 @PrePersist void initSeats(){if(availableSeats==null) availableSeats=capacity;}
 public Long getId(){return id;} public String getCode(){return code;} public void setCode(String v){code=v;}
 public String getName(){return name;} public void setName(String v){name=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;} public Integer getSemester(){return semester;} public void setSemester(Integer v){semester=v;}
 public Integer getCredits(){return credits;} public void setCredits(Integer v){credits=v;} public String getFacultyName(){return facultyName;} public void setFacultyName(String v){facultyName=v;}
 public Integer getCapacity(){return capacity;} public void setCapacity(Integer v){capacity=v;} public Integer getAvailableSeats(){return availableSeats;} public void setAvailableSeats(Integer v){availableSeats=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
