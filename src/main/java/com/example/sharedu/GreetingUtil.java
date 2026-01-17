package com.example.sharedu;

import java.time.LocalTime;

public final class GreetingUtil {
    private GreetingUtil() {}

    public static String greetingFor(String name) {
        var hour = LocalTime.now().getHour();
        var prefix = (hour < 12) ? "Good morning" : (hour < 18) ? "Good afternoon" : "Good evening";
        return prefix + ", " + (name == null || name.isBlank() ? "friend" : name.trim()) + "!";
    }
}
