package com.example.OrganizationTestTask.entity;

import com.example.OrganizationTestTask.title.Position;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Position position;
    private String fullName;
    private LocalDate birthday;
    private double salary;
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Employee() {
    }

    public Employee(Position position, String fullName, LocalDate birthday, double salary) {
        this.position = position;
        this.fullName = fullName;
        this.birthday = birthday;
        this.salary = salary;
    }
}
