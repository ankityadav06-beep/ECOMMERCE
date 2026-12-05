package org.example.ecommerce.Repository;

import org.example.ecommerce.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository <Role,Long> {
Role findByName(String name );

}
