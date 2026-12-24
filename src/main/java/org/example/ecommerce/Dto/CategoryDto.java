package org.example.ecommerce.Dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryDto {
    private CategoryDto(){}//ye bnaya h cuz records ka use krre h and vo static hote h and
    //unkim baar baar class bnane ki need ni h to ye ek orivate construcor bna dete h taki agar bahar kahi bhi
    //is class ka object bnaye to vo error dikha de kyunki java har class ka ek default constructor bna hi deta h


    public  record CategoryReq(@NotBlank(message = "name of category") String name ){}
    public record CategoryResp(Long id, String name) {}


}
