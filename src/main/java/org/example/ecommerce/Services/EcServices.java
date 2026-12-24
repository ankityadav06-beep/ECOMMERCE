package org.example.ecommerce.Services;

import org.example.ecommerce.Entity.Products;
import org.example.ecommerce.Entity.User;

public interface EcServices {
    public void addUser(User user);
    public void deleteUser(Long id );
    public void viewUser(Long id );
    public void addPro(Products products);
    public void deletePro(Long id );
    public void viewPro(Long id );
//    public void addUser(User user);
//    public void deleteUser(Long id );
//    public void viewUser(Long id );

}
