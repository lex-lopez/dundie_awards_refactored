package com.ninjaone.dundie_awards.mapper;

import com.ninjaone.dundie_awards.dto.EmployeeDto;
import com.ninjaone.dundie_awards.dto.NewEmployeeRequest;
import com.ninjaone.dundie_awards.dto.PartialUpdateEmployeeRequest;
import com.ninjaone.dundie_awards.dto.UpdateEmployeeRequest;
import com.ninjaone.dundie_awards.model.Employee;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(target = "organizationId", source = "organization.id")
    EmployeeDto toDto(Employee employee);

    Employee toEntity(NewEmployeeRequest request);

    void updateFullEmployee(UpdateEmployeeRequest request, @MappingTarget Employee employee);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updatePartialEmployee(PartialUpdateEmployeeRequest request, @MappingTarget Employee employee);
}
