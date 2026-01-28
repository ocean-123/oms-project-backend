package com.example.storedata.repo;

import com.example.storedata.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmployeeCode(String employeeCode);
    List<Employee> findByStatus(String status);
    List<Employee> findByDepartment(String department);
    List<Employee> findByFullNameContainingIgnoreCase(String name);
}