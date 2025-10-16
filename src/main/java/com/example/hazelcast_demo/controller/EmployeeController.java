package com.example.hazelcast_demo.controller;

import com.example.hazelcast_demo.dto.EmployeeDTO;
import com.example.hazelcast_demo.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(service.createEmployee(dto));
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<EmployeeDTO> getById(@PathVariable String id) {
//        return ResponseEntity.ok(service.getEmployeeById(id));
//    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getById(@PathVariable String id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok) // if present, return 200 OK with body
                .orElseGet(() -> ResponseEntity.notFound().build()); // if absent, return 404
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAll() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> update(@PathVariable String id, @Valid @RequestBody EmployeeDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.updateEmployee(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
