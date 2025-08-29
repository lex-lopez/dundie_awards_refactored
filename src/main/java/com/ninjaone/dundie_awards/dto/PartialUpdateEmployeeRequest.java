package com.ninjaone.dundie_awards.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PartialUpdateEmployeeRequest {
    @Size(min = 1, max = 50, message = "First name must be between 1 and 50 characters")
    private String firstName;

    @Size(min = 1, max = 50, message = "Last name must be between 1 and 50 characters")
    private String lastName;

    @PositiveOrZero(message = "Dundie awards must be greater than or equal to 0")
    private Integer dundieAwards;

    @Positive(message = "Organization ID must be greater than 0")
    private Long organizationId;
}
