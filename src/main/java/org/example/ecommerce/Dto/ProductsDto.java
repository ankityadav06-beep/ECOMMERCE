package org.example.ecommerce.Dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.ecommerce.Entity.Category;
import org.example.ecommerce.Entity.Products;

import java.math.BigDecimal;

public class ProductsDto {

   private ProductsDto productsDto(){
       return null;
   }

   public record CreateProductReq(@NotBlank(message = "name of produt cant be null") String name ,
                                  String desc, @Min(0) Long intialqty, BigDecimal price,
                                  @NotNull Long categoryid){}
    public record UpdateProductReq(String name,String desc,BigDecimal price
            ,Boolean active,@NotNull Long categoryid){}

    public record ProductResponse(
            Long id ,String name ,String desc,BigDecimal price, Long categoryid,String categoryname ,
            int qty,boolean instock
    ){}



}
