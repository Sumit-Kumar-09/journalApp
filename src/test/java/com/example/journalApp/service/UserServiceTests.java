package com.example.journalApp.service;

import com.example.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByUsername() {
        assertNotNull(userRepository.findByUserName("sumit"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"sumit", "john_doe", "jane_smith"})

    public void testFindByUsernameParameterized(String username) {
        assertNotNull(userRepository.findByUserName(username), "User with username '" + username + "' should exist in the database");
    }
}
