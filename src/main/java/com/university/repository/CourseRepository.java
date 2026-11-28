package com.university.repository;
import com.university.model.Course; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface CourseRepository extends JpaRepository<Course,Long>{List<Course> findByActiveTrue(); List<Course> findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase(String name,String code);}
