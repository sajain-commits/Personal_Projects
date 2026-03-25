package com.sanchitjain.journalApp.services;

import com.sanchitjain.journalApp.entity.JournalEntry;
import com.sanchitjain.journalApp.entity.User;
import com.sanchitjain.journalApp.repository.JournalEntryRepository;
import com.sanchitjain.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;  //here this is a interface or yeh run time par
    // journalentryrepository ko yeh call krega usko implement krdega khud se to hme seedha uska access mil jayega
//    or repo ke andr hmne monngo ko extend kra rkha h to neeche save wala method usme alrady implpemented hai
//    to use yeh use krke vo entity ko db mai as a row save krdega

    public void saveEntry(JournalEntry journalEntry){
            journalEntryRepository.save(journalEntry);
        }

    public List<JournalEntry> getAll() {return journalEntryRepository.findAll();}

    public Optional<JournalEntry> findById(ObjectId myId) {
            return journalEntryRepository.findById(myId);
    }

//    public void deleteById(ObjectId myId) { journalEntryRepository.deleteById(myId);}

    @Autowired
    private UserService userService;

    @Transactional //this annotation mean, it treats the whole code asa single unit means
    // if any line throw error then whole code will not get execute.If some lines got executed successfully then it will get rollback
//    all rollback and commit work will be handled by the Interface > PlatformTransactionManager,and this implementation is handled by MongotransactionManager so this anootations helps us to acheive atomicity i.e if one got fail then whole will not execute

    public void saveEntry(JournalEntry journalEntry, String userName) {
        try{
            User user = userService.findByUserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
//            user.setUserName(null);
            user.getJournalEntries().add(saved);
            userService.saveUser(user);
        } catch (Exception e) {
            System.out.println(e);

            throw new RuntimeException("An error occurred while saving the entry.", e);
        }

    }

    @Transactional
    public boolean deleteById(ObjectId myId, String userName) {
        boolean removed = false;
        try{
        User user = userService.findByUserName(userName);
        removed =  user.getJournalEntries().removeIf(x -> x.getId().equals(myId));
       if(removed){
           userService.saveUser(user);
           journalEntryRepository.deleteById(myId);
       }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occurred while delete the entry.",e);
        }
        return removed;
    }


}
