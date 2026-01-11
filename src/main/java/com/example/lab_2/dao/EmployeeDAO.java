package com.example.lab_2.dao;

import com.example.lab_2.dto.EmployeeDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeDAO {
    List<EmployeeDTO> getAll();
    void create(EmployeeDTO employee);
    void update(EmployeeDTO employee);
    void deleteEmployee(Long id);
    Optional<EmployeeDTO> getById(Long id);
}
