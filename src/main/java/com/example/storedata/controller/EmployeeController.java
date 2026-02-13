package com.example.storedata.controller;


import com.example.storedata.model.entity.Employee;
import com.example.storedata.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Employee> create(
            @ModelAttribute Employee employee,
            @RequestParam(required = false) MultipartFile profileImage) {

        return ResponseEntity.ok(employeeService.createEmployee(employee, profileImage));
    }

    @GetMapping
    public List<Employee> all() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> image(@PathVariable Long id) {
        byte[] img = employeeService.getEmployeeImage(id);
        return img != null
                ? ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(img)
                : ResponseEntity.notFound().build();
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Employee update(
            @PathVariable Long id,
            @ModelAttribute Employee employee,
            @RequestParam(required = false) MultipartFile profileImage) {

        return employeeService.updateEmployee(id, employee, profileImage);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
}
