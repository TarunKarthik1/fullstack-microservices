package com.example.employeeservice.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.employeeservice.exception.ResourceNotFoundException;
import com.example.employeeservice.model.Employee;
import com.example.employeeservice.repository.EmployeeRepository;

//@CrossOrigin(origins = {"http://localhost:4200", "https://9ac8-115-97-230-18.ngrok-free.app"})
@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // 👥 Accessible by ADMIN and USER
    @GetMapping("/employee")
    public List<Employee> getAllEmployees() {
        System.out.println("entered controller");
        return employeeRepository.findAll();
    }

    // 👤 Accessible by ADMIN only
    @PostMapping("/employee")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // 👥 Accessible by ADMIN and USER
    @GetMapping("employee/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee doesn't exist with that Id " + id));
        return ResponseEntity.ok(employee);
    }

    // ✏️ Accessible by ADMIN only
    @PutMapping("employee/{id}")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee) {
        Employee employ = employeeRepository.findById(employee.getId())
            .orElseThrow(() -> new ResourceNotFoundException("Employee doesn't exist with that ID, can't update " + employee.getId()));
        employ.setFirstName(employee.getFirstName());
        employ.setLastName(employee.getLastName());
        employ.setEmailId(employee.getEmailId());
        Employee updatedEmployee = employeeRepository.save(employ);
        return ResponseEntity.ok(updatedEmployee);
    }

    // ❌ Accessible by ADMIN only
    @DeleteMapping("employee/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable Long id) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found " + id));
        employeeRepository.delete(employee);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
