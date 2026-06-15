package com.employee.management.dto;

import com.employee.management.model.OrderStatus;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemDTO> Item;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
