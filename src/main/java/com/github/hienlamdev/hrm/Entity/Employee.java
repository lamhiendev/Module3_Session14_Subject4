package com.github.hienlamdev.hrm.Entity;

import jakarta.persistence.Entity;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Employee {
    private long id;
    private String fullName;
    private double salary;
    private String email;

    private String department;

    private String avatarUrl;
}
