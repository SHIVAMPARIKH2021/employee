package com.emfs.employee.model;

import jakarta.validation.constraints.Email;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

@Data
public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    @Email
    private String email;
    private Date dateOfBirth;
    private Date hireDate;
    private int jobId;
    private int managerId;
    private String status;
    private Timestamp createdAt;
    private Timestamp modifiedAt;
    private String createdBy;
    private String modifiedBy;
    private int statusId;
}
