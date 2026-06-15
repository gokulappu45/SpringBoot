package com.employee.management.dto;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductResponse {
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private Integer stockQuantity;
    private String ImageUrl;
    private Boolean active;
}
