package com.example.OrganizationTestTask.service;

import com.example.OrganizationTestTask.dto.RequestCreateEmployee;
import com.example.OrganizationTestTask.dto.RequestUpdateEmployee;
import com.example.OrganizationTestTask.dto.ResponseGetEmployee;
import com.example.OrganizationTestTask.entity.Employee;
import com.example.OrganizationTestTask.exception.NotFoundException;
import com.example.OrganizationTestTask.repository.EmployeeRepository;
import com.example.OrganizationTestTask.title.Position;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repository;
    private final MoneyService moneyService;
    public Employee createEmployee(RequestCreateEmployee request){
        Employee employee = new Employee();
        employee.setPosition(request.position());
        employee.setFullName(request.fullName());
        employee.setBirthday(request.birthday());
        employee.setSalary(moneyService.payrollСalc(employee.getPosition()));
        return repository.save(employee);
    }
    public ResponseGetEmployee getEmployeeById(Long id){
        Employee emp = repository.findById(id).orElseThrow(NotFoundException::new);
        return  new ResponseGetEmployee(emp.getFullName(),emp.getPosition(),emp.getSalary(),emp.getBirthday(),emp.getCreatedAt());
    }
    public Employee updateEmployee(RequestUpdateEmployee request){
        Employee employee = repository.findById(request.id()).orElseThrow(NotFoundException::new);
        employee.setPosition(request.position());
        employee.setFullName(request.fullName());
        employee.setBirthday(request.birthday());
        employee.setSalary(moneyService.payrollСalc(employee.getPosition()));
        return repository.save(employee);
    }
    public void deleteEmployee(Long id){
        Employee employee = repository.findById(id).orElseThrow(NotFoundException::new);
        repository.delete(employee);
    }
    public Page<Employee> getEmployeesPage(Pageable pageable, String filter){
        if (filter==null || filter.isBlank()){
            return repository.findAll(pageable);
        }
        switch (filter.toUpperCase().strip()){
            case "TRAINEE"-> {
                return repository.findByPosition(Position.Trainee,pageable);
            }
            case "JUNIOR"-> {
                return repository.findByPosition(Position.Junior,pageable);
            }
            case "MIDDLE"-> {
                return repository.findByPosition(Position.Middle,pageable);
            }
            case "SENIOR"-> {
                return repository.findByPosition(Position.Senior,pageable);
            }
            case "PRINCIPAL"-> {
                return repository.findByPosition(Position.Principal,pageable);
            }
            default -> {
                return repository.findByFullNameContainingIgnoreCase(filter.strip(),pageable);
            }
        }
    }
}
