package com.example.lab_2.service.impl;

import com.example.lab_2.dao.EmployeeDAO;
import com.example.lab_2.dto.EmployeeDTO;
import com.example.lab_2.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeDAO employeeDao;

    @Override
    public List<EmployeeDTO> getAll() {
        return employeeDao.getAll();
    }

    @Override
    public EmployeeDTO getById(Long id) {
        return employeeDao.getById(id).orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public void create(EmployeeDTO employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee can't be null");
        }
        if (employee.getOrganizationDTO() == null) {
            throw new IllegalArgumentException("OrganizationId can't be null");
        }
        employeeDao.create(employee);
    }

    @Override
    public void update(EmployeeDTO employee) {
        if (employee.getId() == null) {
            throw new IllegalArgumentException("Id can't be null with update");
        }
        if (employeeDao.getById(employee.getId()).isEmpty()) {
            throw new IllegalArgumentException("Can't find employee with id = %d".formatted(employee.getId()));
        }
        employeeDao.update(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeDao.deleteEmployee(id);
    }
}
