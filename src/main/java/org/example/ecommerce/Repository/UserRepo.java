package org.example.ecommerce.Repository;

import org.example.ecommerce.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
   Optional<User> findByName(String name);
   Optional<User >  findByEmailOrName(String name,String email);
    Boolean existsByName(String name );
    User findByRole(String name);



}
