package com.InternshipProject.backend.Repo;

import com.InternshipProject.backend.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
