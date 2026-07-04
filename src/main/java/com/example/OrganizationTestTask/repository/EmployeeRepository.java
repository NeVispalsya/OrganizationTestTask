package com.example.OrganizationTestTask.repository;

import com.example.OrganizationTestTask.entity.Employee;
import com.example.OrganizationTestTask.title.Position;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Page<Employee>findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Page<Employee>findByPosition(Position position, Pageable pageable);
}
