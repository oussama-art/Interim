package com.TroisN.Service.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "candidates")
public class Candidate extends User {

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    private String skills;

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    private String professional;

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    private String cin;

    @NotBlank
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
    private String cssNumber;

    @Column(nullable = false)
    private String cvPath;

}
