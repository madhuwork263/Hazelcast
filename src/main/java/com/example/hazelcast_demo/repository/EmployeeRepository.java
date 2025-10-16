package com.example.hazelcast_demo.repository;

import com.example.hazelcast_demo.entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
}
