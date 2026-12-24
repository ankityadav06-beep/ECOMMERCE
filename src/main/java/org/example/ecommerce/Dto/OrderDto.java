package org.example.ecommerce.Dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.example.ecommerce.Entity.User;
import org.example.ecommerce.OrderStatus;

import java.math.BigDecimal;

public class OrderDto {

    private Long id ;
    private User user;private BigDecimal total_amt ;
    private OrderStatus status;
}
