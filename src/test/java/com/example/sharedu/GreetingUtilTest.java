package com.example.sharedu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreetingUtilTest {
    @Test
    void greetingDefaultsToFriend() {
        var s = GreetingUtil.greetingFor(" ");
        assertTrue(s.contains("friend"));
    }
}
