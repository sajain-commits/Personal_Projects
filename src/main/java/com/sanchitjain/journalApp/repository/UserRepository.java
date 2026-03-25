package com.sanchitjain.journalApp.repository;

import com.sanchitjain.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


//mongorepo which got extended here requires two paras, one is entity and second is datatype of that entity
public interface UserRepository extends MongoRepository<User, ObjectId> {
        User findByUserName(String userName);

    void deleteByUserName(String name);
}





