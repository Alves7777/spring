package com.alves.first_spring_app.repository;

import com.alves.first_spring_app.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    
    UserDetails findByLogin(String login);
}

