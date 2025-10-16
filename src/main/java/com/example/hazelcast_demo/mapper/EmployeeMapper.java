package com.example.hazelcast_demo.mapper;

import com.example.hazelcast_demo.dto.EmployeeDTO;
import com.example.hazelcast_demo.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeDTO dto) {
        return Employee.builder()
                .id(dto.getId())
                .name(dto.getName())
                .department(dto.getDepartment())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .build();
    }

    public EmployeeDTO toDto(Employee entity) {
        return EmployeeDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .department(entity.getDepartment())
                .email(entity.getEmail())
                .salary(entity.getSalary())
                .build();
    }
}
