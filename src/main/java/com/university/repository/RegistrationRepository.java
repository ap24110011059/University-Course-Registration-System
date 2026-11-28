package com.university.repository;
import com.university.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface RegistrationRepository extends JpaRepository<Registration,Long>{List<Registration> findByStudentIdAndStatus(Long studentId,String status); boolean existsByStudentIdAndCourseIdAndStatus(Long studentId,Long courseId,String status); long countByStatus(String status);}
