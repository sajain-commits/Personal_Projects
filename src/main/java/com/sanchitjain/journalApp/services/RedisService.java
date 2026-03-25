package com.sanchitjain.journalApp.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sanchitjain.journalApp.api.response.WeatherResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class RedisService {
    @Autowired
    private RedisTemplate redisTemplate;


    public <T> T get(String key, Class<T> entityClass) {
        try {
            Object o = redisTemplate.opsForValue().get(key);
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(o.toString(), entityClass);
        } catch (Exception e) {
            log.error("Exception ", e);
            return null;
        }
    }
        public void set(String key,Object o, Long ttl){  //here we are setting the expiration time of the redis data cache so that it can go to db for getting the response
            try{
                ObjectMapper objectMapper = new ObjectMapper();
                String jsoValue = objectMapper.writeValueAsString(o);
             redisTemplate.opsForValue().set(key, jsoValue, ttl, TimeUnit.SECONDS);
            } catch (Exception e) {
                log.error("Exception ", e);
            }

    }
}
