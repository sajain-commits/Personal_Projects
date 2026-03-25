package com.sanchitjain.journalApp.services;

import com.sanchitjain.journalApp.entity.JournalEntry;
import com.sanchitjain.journalApp.entity.User;
import com.sanchitjain.journalApp.repository.JournalEntryRepository;
import com.sanchitjain.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {

    //private - har class ka alg instance hoga to we use private
    // static - sabhi journalentryservice ke isntances ke lie ek hi instance bne to we use static
    //final - for get rid of accidental reassignement
//    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    @Autowired
    private UserRepository userRepository;
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean saveNewEntry(User user){
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            log.error("Error occured for {} :", user.getUserName(), e);
            return false;
        }
        }


    public void saveUser(User user){  //here we use the encrypt method  to store the password

        userRepository.save(user);
    }

   public List<User> getAll() {return userRepository.findAll();}

    public Optional<User> findById(ObjectId myId) {
            return userRepository.findById(myId);
    }

    public void deleteById(ObjectId myId) { userRepository.deleteById(myId);}

    public User findByUserName(String userName){
        return userRepository.findByUserName((userName));
    }


    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepository.save(user);
    }
}
