package com.week6.week_6_e_commerce.repository;

import com.week6.week_6_e_commerce.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;


import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {


        Optional<User> findByEmail(String email);

        List<User> findByRole(String role);

        // Check if an email already exists (useful for registration validation)
        boolean existsByEmail(String email);

        // Find by name containing a keyword (case-insensitive search)
        List<User> findByNameContainingIgnoreCase(String keyword);

        // ---- Custom JPQL Queries ----

        // Find user by email and role
        @Query("SELECT u FROM User u WHERE u.email = :email AND u.role = :role")
        Optional<User> findByEmailAndRole(@Param("email") String email, @Param("role") String role);

        // ---- Native SQL Query ----

        // Get total count of users per role (for admin dashboard reporting)
        @Query(value = "SELECT role, COUNT(*) as total FROM Users GROUP BY role", nativeQuery = true)
        List<Object[]> countUsersByRole();

}
