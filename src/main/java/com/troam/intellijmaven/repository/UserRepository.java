package com.troam.intellijmaven.repository;

import com.troam.intellijmaven.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}


