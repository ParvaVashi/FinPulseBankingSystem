package com.example.finpulsebankingsystem.repository;

import com.example.finpulsebankingsystem.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Register user (INSERT)
    public int saveUser(User user) {

        String sql = """
        INSERT INTO users
        (username, full_name, email, phone, address, date_of_birth,
         government_id, account_type, password, role)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getDateOfBirth(),
                user.getGovernmentId(),
                user.getAccountType(),
                user.getPassword(),
                user.getRole()
        );
    }


    // Find user by username (SELECT)
    public User findByUsername(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> new User(
                        rs.getLong("user_id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getDate("date_of_birth"),
                        rs.getString("government_id"),
                        rs.getString("account_type"),
                        rs.getString("password"),
                        rs.getString("role")
                ),
                username
        );

    }
}
