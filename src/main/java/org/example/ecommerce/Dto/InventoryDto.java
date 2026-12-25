package org.example.ecommerce.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class InventoryDto {
    private InventoryDto (){}

    public record UpdateInventory(@Min(0) int qty ){}
    public record InventoryResponse(Long productid,String name ,int qty){}

}
