package com.university.repository;
import com.university.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface UserRepository extends JpaRepository<AppUser,Long>{Optional<AppUser> findByEmail(String email); boolean existsByEmail(String email); boolean existsByStudentId(String id); List<AppUser> findByRole(Role role);}
