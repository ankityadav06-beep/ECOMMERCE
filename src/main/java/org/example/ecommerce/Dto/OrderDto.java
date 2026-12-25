package org.example.ecommerce.Dto;

import jakarta.validation.constraints.NotNull;
import org.example.ecommerce.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {
  private OrderDto (){}
    public record PlaceOrderReq(@NotNull Long addressid){}
    public record UpdateOrderReq(@NotNull OrderStatus status){}
    public record OrderItemResponse(Long productid ,String name ,int qty,BigDecimal priceatpurchase,
                                    BigDecimal subtotal){}
    public record OrderResponse(Long id , OrderStatus status, BigDecimal totalAmount,
                                LocalDateTime createdAt, Long addressId,
                                List<OrderItemResponse> items){}



}
