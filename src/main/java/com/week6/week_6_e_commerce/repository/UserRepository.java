package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
