package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

// A field that is omitted or null is left unchanged.
public record CustomerProfilePatchRequest(
        @Pattern(regexp = "(?s).*\\S.*") @Size(max = 255) String name,
        @Pattern(regexp = "(?s).*\\S.*") @Email @Size(max = 255) String email,
        @Pattern(regexp = "(?s).*\\S.*") @Size(max = 2000) String description,
        @Size(min = 1) Set<@NotBlank @Size(max = 255) String> areaTags) {
}