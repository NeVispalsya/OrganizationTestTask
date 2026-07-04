package com.example.OrganizationTestTask.controller;

import com.example.OrganizationTestTask.dto.RequestCreateEmployee;
import com.example.OrganizationTestTask.dto.RequestUpdateEmployee;
import com.example.OrganizationTestTask.service.EmployeeService;
import com.example.OrganizationTestTask.title.Position;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService service;
    @GetMapping("/")
    public String home(){
        return "home";
    }

    @PostMapping("/create")
    public String createEmployee(@RequestParam Position position,
                                 @RequestParam String fullName,
                                 @RequestParam LocalDate birthday){
        service.createEmployee(new RequestCreateEmployee(position,fullName,birthday));

        return  "redirect:/employee/employees";
    }
    @PostMapping("/update")
    public String updateEmployee(@RequestParam Position position,
                                 @RequestParam String fullName,
                                 @RequestParam LocalDate birthday,
                                 @RequestParam Long id){
        service.updateEmployee(new RequestUpdateEmployee(id,position,fullName,birthday));
        return  "redirect:/employee/employees";
    }
    @PostMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id){
        service.deleteEmployee(id);
        return  "redirect:/employee/employees";
    }
    @GetMapping("/employees")
    public String getEmployees(Model model,@PageableDefault(size = 10) Pageable pageable,@RequestParam(required = false) String filter){
         model.addAttribute("employeePage",service.getEmployeesPage(pageable,filter));
        return "employees";
    }
}
