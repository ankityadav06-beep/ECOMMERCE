package org.example.ecommerce.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AddressDto {
    private AddressDto (){}

    public record AddressReq(String city , String state , @NotNull @Min(6)Long pincode){}
    public record AddressResponse(
            Long id,
            String city, String state, String pincode
    ) {}


}
