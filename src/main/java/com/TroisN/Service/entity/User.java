package com.TroisN.Service.entity;

import com.TroisN.Service.enums.RoleType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    protected Long id;


    @Column(nullable = true)
    protected String firstName;

    @Column(nullable = true)
    protected String lastName;


    @Schema(hidden = true)
    protected LocalDate loggedAt;


    @JsonIgnore
    @Schema(hidden = true)
    @Column(nullable = false, updatable = false)
    protected LocalDateTime createdAt;

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    protected String phoneNumber;

    @NotBlank
    @Email
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    protected String emailAddress;

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    protected String password;



    @NotNull
    @Min(0)
    protected Integer experienceYear;

    @Schema(hidden = true)
    @Enumerated(EnumType.STRING)
    protected RoleType role;


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
