package org.demo.springbootvalidations.controller;

import jakarta.validation.Valid;
import org.demo.springbootvalidations.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @PostMapping("/createEmployee")
    public ResponseEntity<String> createEmployee(
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok("Employee created successfully");
    }
}
