package com.example.storedata.service.Impl;

import com.example.storedata.model.entity.Employee;
import com.example.storedata.repo.EmployeeRepository;
import com.example.storedata.service.EmployeeService;
import com.example.storedata.util.FileStorageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private FileStorageUtil fileStorageUtil;

    @Override
    public Employee createEmployee(Employee employee, MultipartFile profileImage) {
        try {
            employee.setStatus("ACTIVE");

            if (profileImage != null && !profileImage.isEmpty()) {
                String filename = fileStorageUtil.saveFile(profileImage);
                employee.setProfileImage(filename);
            }

            return employeeRepo.save(employee);

        } catch (IOException e) {
            throw new RuntimeException("Failed to save employee image", e);
        }
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public List<Employee> getActiveEmployees() {
        return employeeRepo.findByStatus("ACTIVE");
    }

    @Override
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepo.findByFullNameContainingIgnoreCase(name);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employeeData, MultipartFile profileImage) {
        try {
            Employee employee = getEmployeeById(id);

            employee.setEmployeeCode(employeeData.getEmployeeCode());
            employee.setFullName(employeeData.getFullName());
            employee.setEmail(employeeData.getEmail());
            employee.setPhone(employeeData.getPhone());
            employee.setDepartment(employeeData.getDepartment());
            employee.setDesignation(employeeData.getDesignation());
            employee.setJoinDate(employeeData.getJoinDate());
            employee.setAddress(employeeData.getAddress());
            employee.setStatus(employeeData.getStatus());

            // Image update
            if (profileImage != null && !profileImage.isEmpty()) {
                if (employee.getProfileImage() != null) {
                    fileStorageUtil.deleteFile(employee.getProfileImage());
                }
                String filename = fileStorageUtil.saveFile(profileImage);
                employee.setProfileImage(filename);
            }

            return employeeRepo.save(employee);

        } catch (IOException e) {
            throw new RuntimeException("Failed to update employee image", e);
        }
    }

    @Override
    public void deleteEmployee(Long id) {
        try {
            Employee employee = getEmployeeById(id);
            if (employee.getProfileImage() != null) {
                fileStorageUtil.deleteFile(employee.getProfileImage());
            }
            employeeRepo.deleteById(id);

        } catch (IOException e) {
            throw new RuntimeException("Failed to delete employee image", e);
        }
    }

    @Override
    public byte[] getEmployeeImage(Long id) {
        try {
            Employee employee = getEmployeeById(id);
            return employee.getProfileImage() != null
                    ? fileStorageUtil.loadFile(employee.getProfileImage())
                    : null;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load image", e);
        }
    }
}