package com.sanchitjain.journalApp.cache;

import com.sanchitjain.journalApp.entity.ConfigJournalAppEntity;
import com.sanchitjain.journalApp.repository.ConfigJournalAppRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public Map<String, String> App_Cache;

    @Autowired
    private ConfigJournalAppRepository configJournalAppRepository;

    @PostConstruct
    public void init(){
        App_Cache = new HashMap<>();  //it always reinitalize the method whenever we call the apu, if someone changes the api key or value, it need restart of application so to avoid this, we initialised it here.
        List<ConfigJournalAppEntity> all = configJournalAppRepository.findAll();
        for(ConfigJournalAppEntity configJournalAppEntity: all){
            App_Cache.put(configJournalAppEntity.getKey(), configJournalAppEntity.getValue());
        }

    }
}
