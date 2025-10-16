package com.example.hazelcast_demo.service;

import com.example.hazelcast_demo.dto.EmployeeDTO;
import com.example.hazelcast_demo.entity.Employee;
import com.example.hazelcast_demo.mapper.EmployeeMapper;
import com.example.hazelcast_demo.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheNames = "employeeCache")
@Slf4j
public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

//    @Cacheable(key = "#id")
//    public EmployeeDTO getEmployeeById(String id) {
//        Employee employee = repository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found"));
//        return mapper.toDto(employee);
//    }

    @Cacheable(key = "#id")
    public Optional<EmployeeDTO> getEmployeeById(String id) {
        log.info("Fetching Employee by ID: {}", id);

        // Simulate a slow method
        try {
            Thread.sleep(2000); // 2 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Fetch from repository and map to DTO
        return repository.findById(id)
                .map(mapper::toDto);
    }


//    @CacheEvict(allEntries = true)
//    public EmployeeDTO createEmployee(EmployeeDTO dto) {
//        Employee employee = mapper.toEntity(dto);
//        Employee saved = repository.save(employee);
//        return mapper.toDto(saved);
//    }

    @CacheEvict(allEntries = true)
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee employee = mapper.toEntity(dto);

        // Generate ID automatically if not present
        employee.generateIdIfAbsent();

        try {
            Employee saved = repository.save(employee); // Will throw error if email already exists
            return mapper.toDto(saved);
        } catch (Exception e) {
            throw new RuntimeException("Email must be unique: " + dto.getEmail(), e);
        }
    }


    @CachePut(key = "#dto.id")
    public EmployeeDTO updateEmployee(EmployeeDTO dto) {
        Employee employee = mapper.toEntity(dto);
        Employee updated = repository.save(employee);
        return mapper.toDto(updated);
    }

    @CacheEvict(key = "#id")
    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }

    @Cacheable
    public List<EmployeeDTO> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
