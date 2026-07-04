package com.example.OrganizationTestTask.dto;

import com.example.OrganizationTestTask.title.Position;

import java.time.LocalDate;
public record RequestUpdateEmployee(Long id, Position position, String fullName, LocalDate birthday) {
}
