package com.TroisN.Service.dto.client;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClientCreateRequest {


    private String firstName;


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
    private String title;

    private String description;

    @NotBlank
    private String sector;

    @NotNull
    @Min(0)
    private Integer nbEmployee;

}
