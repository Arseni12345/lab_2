package com.example.lab_2.service;

import com.example.lab_2.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAll();
    EmployeeDTO getById(Long id);
    void create(EmployeeDTO employee);
    void update(EmployeeDTO employee);
    void deleteEmployee(Long id);
}
