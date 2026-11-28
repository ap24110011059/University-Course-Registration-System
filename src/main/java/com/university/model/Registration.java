package com.university.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="registrations", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","course_id"}))
public class Registration {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private AppUser student;
 @ManyToOne(optional=false,fetch=FetchType.EAGER) private Course course;
 @Column(nullable=false) private LocalDateTime registeredAt=LocalDateTime.now();
 @Column(nullable=false) private String status="REGISTERED";
 public Registration(){} public Registration(AppUser s,Course c){student=s;course=c;}
 public Long getId(){return id;} public AppUser getStudent(){return student;} public Course getCourse(){return course;} public LocalDateTime getRegisteredAt(){return registeredAt;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
