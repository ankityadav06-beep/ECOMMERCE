package org.example.ecommerce.Repository;

import org.example.ecommerce.Entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepo extends JpaRepository<Products,Long >
{
    Optional<Products> findByName(String name );
    Boolean existsByName(String name );
}
