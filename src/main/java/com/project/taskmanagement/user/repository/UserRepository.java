package com.project.taskmanagement.user.repository;

import com.project.taskmanagement.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByuserEmail(String userEmail);
    Boolean existsByuserEmail(String userEmail);
}
