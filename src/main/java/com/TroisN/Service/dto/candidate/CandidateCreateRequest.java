package com.TroisN.Service.dto.candidate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CandidateCreateRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    @Email
    private String emailAddress;

    @NotBlank
    private String password;

    @NotBlank
    private String confirmPassword;

    @NotNull
    @Min(0)
    private Integer experienceYear;


    @NotBlank
    private String skills;

    @NotBlank
    private String professional;

    @NotBlank
    private String cin;

    @NotBlank
    private String cssNumber;
}
