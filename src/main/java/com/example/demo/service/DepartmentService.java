package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        // Requirement 3: Deleting a department is not allowed if employees are mapped
        // to it.
        if (employeeRepository.existsByDepartmentId(id)) {
            throw new RuntimeException("Cannot delete department as it has employees assigned to it.");
        }
        departmentRepository.deleteById(id);
    }
}
