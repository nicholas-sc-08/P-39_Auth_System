package tech.auth.springsecurity.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import tech.auth.springsecurity.model.Role;

@Repository
public interface RoleRepo extends CrudRepository<Role, Integer>{
    
}
