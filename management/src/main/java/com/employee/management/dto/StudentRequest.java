package com.employee.management.dto;

import com.employee.management.model.Address;
import lombok.Data;

@Data
public class StudentRequest {
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private Address address;
}
