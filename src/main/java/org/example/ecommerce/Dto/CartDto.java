package org.example.ecommerce.Dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class CartDto {
    private CartDto cartDto(){}

    public  record  AddToCartReq(@NotNull Long  productid,Long quantity){}
    public record UpdateCartItemReq(Long quantity){}
    public record CartItemresponse(Long id , Long productid, String productname, BigDecimal price,
                                   Long quantity,Long subtotal
                                   ){}
    public record CartResponse(Long id , List<CartItemresponse> items ,BigDecimal total){}

}
