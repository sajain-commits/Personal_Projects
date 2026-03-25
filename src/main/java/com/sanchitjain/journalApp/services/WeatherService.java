package com.sanchitjain.journalApp.services;

import com.sanchitjain.journalApp.api.response.WeatherResponse;
import com.sanchitjain.journalApp.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {


//    private static final String apiKey = "2dea7159ddaa3a292250a72f1f758286";
//not like this as mentioned in upper line because, api key will get public, so we keep it private in yml file,
// and here we remove the static word because, static belongs to class and spring will not touch the static variables
// because it may affect the other instances as well. All instances shares the static variable

    @Value("${weather.api.key}")
    private String apiKey;
//    private static final String API = "http://api.weatherstack.com/current?access_key=API_KEY&query=CITY";

    @Autowired
    private RestTemplate restTemaplate;
    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;  //redis service is a generic class having generic datatypes. so here we are getting the city data and save in redis to get rid off future calls in api
    //so below we are storing the city with the class as weatherresponse which means us key ka jo response hoga vo kis pojo class mai convert krna hai apko. islie yha weather use kr rhe. agr in future user save krarna hai to userclass denge.

    public WeatherResponse getWeather(String city){
        WeatherResponse weatherResponse = redisService.get("weather of " + city, WeatherResponse.class);
        if(weatherResponse!=null){
            return weatherResponse;
        }else{
            String finalAPI = appCache.App_Cache.get("weather_api").replace("<city>", city).replace("<apikey>", apiKey);
            ResponseEntity<WeatherResponse> response = restTemaplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResponse.class);
            WeatherResponse body = response.getBody();
            if(body!=null){
                redisService.set("weather of "+ city, body, 300l);
            }
            return body;
        }

    }

}
