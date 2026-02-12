package com.ecommerce.auth_service.repository;

import com.ecommerce.auth_service.entity.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthUserRepository  extends JpaRepository<AuthUser,Long> {
    Optional<AuthUser> findByUsername(String username);
}
