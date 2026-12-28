package com.shuvora.repository;

import com.shuvora.domain.User_Roles;
import com.shuvora.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByEmail(String email);
    long countByRole(User_Roles role);
}
