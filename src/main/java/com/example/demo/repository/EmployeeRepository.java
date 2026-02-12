package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByDepartmentId(Long departmentId);

    List<Employee> findByManagerId(Long managerId);

    @Modifying
    @Query("UPDATE Employee e SET e.manager = NULL WHERE e.manager.id = :managerId")
    void unsetManagerForSubordinates(Long managerId);
}
