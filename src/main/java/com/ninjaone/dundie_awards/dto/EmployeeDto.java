package com.ninjaone.dundie_awards.dto;

import lombok.Data;

@Data
public class EmployeeDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer dundieAwards;
    private Long organizationId;
}
