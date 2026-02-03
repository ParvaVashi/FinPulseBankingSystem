package com.example.finpulsebankingsystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private Long userId;

    private String username;

    private String fullName;

    private String email;

    private String phone;

    private String address;

    private Date dateOfBirth;

    private String governmentId;

    private String accountType;

    private String password;

    private String role;
}
