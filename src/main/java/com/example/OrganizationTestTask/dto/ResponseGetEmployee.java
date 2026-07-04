package com.example.OrganizationTestTask.dto;

import com.example.OrganizationTestTask.title.Position;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ResponseGetEmployee(String fullName, Position position, double salary, LocalDate birthday,
                                  LocalDateTime createdAt) {
}
