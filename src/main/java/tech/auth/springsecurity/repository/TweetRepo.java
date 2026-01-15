package tech.auth.springsecurity.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import tech.auth.springsecurity.model.Tweet;

@Repository
public interface TweetRepo extends CrudRepository<Tweet, Integer>{
    
}
