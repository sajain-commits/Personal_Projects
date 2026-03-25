package com.sanchitjain.journalApp.repository;

import com.sanchitjain.journalApp.entity.ConfigJournalAppEntity;
import com.sanchitjain.journalApp.entity.JournalEntry;
import com.sanchitjain.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {
}





