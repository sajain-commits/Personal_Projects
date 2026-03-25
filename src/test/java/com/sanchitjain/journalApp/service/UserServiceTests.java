//package com.sanchitjain.journalApp.service;
//
//import com.sanchitjain.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@SpringBootTest
//public class UserServiceTests {
//
//    @Autowired
//    private UserRepository userRepository;
//    @Disabled @Test
//    public void testFindByUserName(){
//        assertNotNull(userRepository.findByUserName("Ram"));
//        assertEquals(6,2+4);
//    }
//
//    @ParameterizedTest
//    @CsvSource({
//            "1,2,4",
//            "2,2,4",
//            "3,9,12"
//    })
//    public void Test(int a, int b, int expected){
//        assertEquals(expected, a+b);
//    }
//}
