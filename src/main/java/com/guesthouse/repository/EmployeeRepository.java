package com.guesthouse.repository;

import com.guesthouse.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Optional<Employee> findByMobile(String mobile);
    Optional<Employee> findByEmployeeId(String employeeId);
}