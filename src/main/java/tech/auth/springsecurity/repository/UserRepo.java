package tech.auth.springsecurity.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import tech.auth.springsecurity.model.User;

@Repository
public interface UserRepo extends CrudRepository<User, Integer>{
    
}
