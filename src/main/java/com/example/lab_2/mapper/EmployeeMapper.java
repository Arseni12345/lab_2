package com.example.lab_2.mapper;

import com.example.jooq.tables.pojos.Employee;
import com.example.lab_2.dto.EmployeeDTO;
import com.example.lab_2.dto.OrganizationDTO;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    EmployeeDTO toDTO(Employee employee);
    @Mapping(source = "organizationDTO.id", target = "organizationId")
    Employee toPojo(EmployeeDTO employee);

    @AfterMapping
    private void setOrganizationDTO(Employee employee, @MappingTarget EmployeeDTO employeeDTO) {
        if (employee != null && employee.getOrganizationId() != null) {
            employeeDTO.setOrganizationDTO(
                    OrganizationDTO.builder()
                            .id(employee.getOrganizationId())
                            .build()
            );
        }
    }
}
