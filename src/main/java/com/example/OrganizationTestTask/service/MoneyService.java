package com.example.OrganizationTestTask.service;

import com.example.OrganizationTestTask.title.Position;
import org.springframework.stereotype.Service;

@Service
public class MoneyService {
    public double payrollСalc(Position position){
        return switch (position){
            case Trainee -> 500.0;
            case Junior -> 800.0;
            case Middle -> 1500.0;
            case Senior -> 3000.0;
            case Principal -> 5000.0;
        };
    }
}
