package com.sanchitjain.journalApp.controller;

import com.sanchitjain.journalApp.entity.JournalEntry;
import com.sanchitjain.journalApp.entity.User;
import com.sanchitjain.journalApp.services.JournalEntryService;
import com.sanchitjain.journalApp.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
//this controlller is used to define the api endpoints here.
// Bascially RestController is used create a bean + provide the additional features
// @requestMapping is used to create the API of the class
// so here the workflow
// > We have main runner class "JournalApplication" used torun the project.
//this is the controller class where we used to do coding stufff. So here we defined the list as a hashmap
// post that we have added the api methods for get and post.
// getmapping is used to get the data from the postman
// postmapping is used to post the data in the postman, but after adding the data through API
// we don't have a db here so here we are adding that data under createEntry method everytime we re-run the application
//for that we need to use @RequestBody which is like saying, spring take the data from the request and turn it into a java object that i can use is my code.
// now requestbody kaisi chahiye hme, entity ke andr ek clas h usi trah se hm content send krenge by calling that as JournalEntry myEntry to vo JournalEntry ka ek instance bna dega
// we add in the method just like > journalentries mai as a "journalEntries.put()"
// after adding in that method we can get that data in jSON format using @GetMaping method.
// here if we use only the annotation not mentioned any API path thn we can use only mthods once
// we can't use getMapping twice without defining the path as right now we have a common url i.e. localhost:8080/journal
// if we want to use then we need to add the path as well mean har methods ke diff url hona chahiye agr ni hai to methods diff hone chahiye

//what controller does is to create the endpoints and call the services, In services all the code is written
//it islike controller ----> service ----> repository
//to when we run application, we go to postman and call a post request and open mongosh > show dbs >
// use <dbname> > show collections > use <db name> > db <dbname>.find()
// [to get the records andn verify ki postman se db mai entry gyi hai ki nahi]

//user jo bhi details hai vo starting seekhne ke liye hai , neeche functions kaafi modified hai to vo comment kr rkhe h

@RestController
@RequestMapping("/journal")
public class JournalEntityController {

    @Autowired
    private JournalEntryService journalEntryService; //here hmne journalenrryservice ko hmne inject kralia apni class ke andr.
    // iska ek instance runtime pr spring khud bna degi because wer have used autowired and same hmne service mai kia repo ko call krke

//    @GetMapping
//    public List<JournalEntry> getAll() {
//        return journalEntryService.getAll();
//    }

    @Autowired
    private UserService userService;

    @GetMapping("/getEntry")
    public ResponseEntity<?> getAllJournalEntriesOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user  = userService.findByUserName(userName);
        System.out.println("UserName "+ user);
        List<JournalEntry> all = user.getJournalEntries();

        System.out.println("Entries size: " + user.getJournalEntries().size());
        System.out.println("Entries: " + user.getJournalEntries());
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


//    @PostMapping
//    public ResponseEntity<JournalEntry>  createEntry(@RequestBody JournalEntry myEntry) {
//        try {
//            myEntry.setDate(LocalDateTime.now());
//            journalEntryService.saveEntry(myEntry);
//            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        }catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }

        @PostMapping()
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
        try {
            myEntry.setDate(LocalDateTime.now());
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            journalEntryService.saveEntry(myEntry, userName);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntry(@PathVariable ObjectId myId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUserName(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
            if(journalEntry.isPresent()){
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }
        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        boolean removed = journalEntryService.deleteById(myId, userName);
        if(removed){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

//@PutMapping("id/{myId}")
//    public ResponseEntity<?> updateJournalEntry(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry) {
//        JournalEntry old = journalEntryService.findById(myId).orElse(null);
//        if (old != null) {
//            old.setTitle(newEntry.getTitle() != null || newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
//            old.setContent((newEntry.getContent() != null || newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent()));
//            journalEntryService.saveEntry(old);
//            return new ResponseEntity<>(old,HttpStatus.OK);
//        }
//        //what is happening in above code is, we are getting the title and contnent of that id and
//        // check agr new dia hua blank ya null hai to change na kre, agr nahi hai to update krde
//    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }

    @PutMapping("id/{myId}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUserName(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
            if(journalEntry.isPresent()){
                JournalEntry old = journalEntry.get();
                old.setTitle(newEntry.getTitle() != null || newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
                old.setContent((newEntry.getContent() != null || newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent()));
                journalEntryService.saveEntry(old);
                return new ResponseEntity<>(old,HttpStatus.OK);
            }
        }
        //what is happening in above code is, we are getting the title and contnent of that id and
        // check agr new dia hua blank ya null hai to change na kre, agr nahi hai to update krde
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}

