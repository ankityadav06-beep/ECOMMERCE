package org.example.ecommerce.Services.impl;

import lombok.AllArgsConstructor;
import org.example.ecommerce.Entity.Products;
import org.example.ecommerce.Entity.User;
import org.example.ecommerce.Repository.ProductRepo;
import org.example.ecommerce.Repository.UserRepo;
import org.example.ecommerce.Services.EcServices;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EcServiceImpl implements EcServices {
    private UserRepo userRepo;
    private ProductRepo productRepo;

    @Override
    public User addUser(User user) {
    User saved= userRepo.save(user);

    }

    @Override
    public void deleteUser(Long id) {

    }

    @Override
    public void viewUser(Long id) {

    }

    @Override
    public void addPro(Products products) {

    }

    @Override
    public void deletePro(Long id) {

    }

    @Override
    public void viewPro(Long id) {

    }
}
