package com.ninjaone.dundie_awards.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateEmployeeRequest {
    @NotNull(message = "First name is required")
    @Size(min = 1, max = 50, message = "First name must be between 1 and 50 characters")
    private String firstName;

    @NotNull(message = "Last name is required")
    @Size(min = 1, max = 50, message = "Last name must be between 1 and 50 characters")
    private String lastName;

    @NotNull(message = "Dundie awards is required")
    @PositiveOrZero(message = "Dundie awards must be greater than or equal to 0")
    private Integer dundieAwards;

    @NotNull(message = "Organization ID is required")
    @Positive(message = "Organization ID must be greater than 0")
    private Long organizationId;
}
