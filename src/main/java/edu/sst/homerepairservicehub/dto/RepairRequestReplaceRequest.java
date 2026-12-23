package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record RepairRequestReplaceRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 2000) String description,
        @NotEmpty Set<@NotBlank @Size(max = 255) String> categoryTags,
        @NotNull Long customerId) {
}