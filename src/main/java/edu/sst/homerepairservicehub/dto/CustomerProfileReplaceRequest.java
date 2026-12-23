package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record CustomerProfileReplaceRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Email @Size(max = 255) String email,
        @NotBlank @Size(max = 2000) String description,
        @NotEmpty Set<@NotBlank @Size(max = 255) String> areaTags) {
}