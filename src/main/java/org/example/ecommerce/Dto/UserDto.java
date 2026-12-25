package org.example.ecommerce.Dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDto {
    private UserDto(){}

   //hm record ka isliye use krree h cuz isme fir apne ko annotations
   // ka use ni krna hoga like of getter and setter and allargconstructor and all
   public record RegisterReq(
           @NotBlank(message = "username should not be blank ")
           String name ,
           @NotBlank(message = "emial should not be empty ")
           @Email(message = "please input correct email ")
           String email,
           @NotBlank(message = "password cannot be empty ")
           @Size(min = 8,message = "atleast 8 characters ")
           String passhash
   ){}

   public record LoginReq( @NotBlank(message = "emial should not be empty ")
                           @Email(message = "please input correct email ")
                           String email,
                           @NotBlank(message = "password cannot be empty ")
                           @Size(min = 8,message = "atleast 8 characters ")
                           String passhash){}

   public record RegResponse(Long id ,String name ,String email,String role ){}
   public record LogResponse( String token ,String type,RegResponse userinfo){}
}
