package com.sentinelx.sentinelx.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sentinelx.sentinelx.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}