package com.TroisN.Service.entity;

import com.TroisN.Service.enums.RoleType;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "users")
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String firstName;
    protected String lastName;

    protected LocalDate loggedAt;
    protected LocalDate createdAt;

    protected String phoneNumber;
    protected String emailAddress;

    protected String password;

    protected int experienceYear;

    @Enumerated(EnumType.STRING)
    protected RoleType role;
}
