package com.ninjaone.dundie_awards.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NewEmployeeRequest {
    @NotNull(message = "First name is required")
    private String firstName;

    @NotNull(message = "Last name is required")
    private String lastName;

    @NotNull(message = "Organization ID is required")
    private Long organizationId;
}
