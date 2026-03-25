package com.sanchitjain.journalApp.scheduler;

import com.sanchitjain.journalApp.cache.AppCache;
import com.sanchitjain.journalApp.entity.JournalEntry;
import com.sanchitjain.journalApp.entity.User;
import com.sanchitjain.journalApp.enums.Sentiment;
import com.sanchitjain.journalApp.repository.UserRepositoryImpl;
import com.sanchitjain.journalApp.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserScheduler {

//    this class is used to send the emails automatically using crons and scheduler

    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired
    private AppCache appCache;

    @Autowired
    private EmailService emailService;

    public void fetchuserAndSendSaMail(){

        //what we are doing is, we are fetching the users whose sentiment is true and get the journal enteries for those. Pick the last 7 days and check for sentiments like, happy, sad, anxious.
        List<User> users = userRepository.getUserForSA();
        for(User user: users){
            List<JournalEntry> journalEntries = user.getJournalEntries();
            List<Sentiment> sentiments = journalEntries.stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(x -> x.getSentiment()).collect(Collectors.toList());
            Map<Sentiment, Integer> sentimentsCounts = new HashMap<>();
            for(Sentiment sentiment: sentiments){
                if(sentiment!=null)
                    sentimentsCounts.put(sentiment, sentimentsCounts.getOrDefault(sentiment, 0)+1);
            }

            Sentiment mostFrequentSentiment = null;
            int maxCount = 0;
            for(Map.Entry<Sentiment, Integer> entry: sentimentsCounts.entrySet()){
                if(entry.getValue()> maxCount){
                    maxCount = entry.getValue();
                    mostFrequentSentiment = entry.getKey();
                }
            }
            if(mostFrequentSentiment!=null){
                emailService.sendEmail(user.getEmail(), "Sentiment for last 7 days ", mostFrequentSentiment.toString());
            }
        }

    }
}
