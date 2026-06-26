package com.interceptapp.db;

import java.util.*;

public class MockLocalStorage {
    private static final Map<String, String> userDatabase = new HashMap<>();
    private static final Set<String> activeSessions = new HashSet<>();

    // Initialize mock data
    static {
        userDatabase.put("admin", "admin123");
        userDatabase.put("johndoe", "password123");
    }

    public static String login(String username, String password) {
        System.out.println("\n[System] Attempting login for user: " + username);
        if (password.equals(userDatabase.get(username))) {
            // Generate a simple random token to act as a session ID
            String token = "TOKEN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            activeSessions.add(token);
            System.out.println("[System] Login successful! Generated Token: " + token);
            return token;
        }
        System.out.println("[System] Login failed! Invalid credentials.");
        return null;
    }

    public static boolean validateToken(String token) {
        return activeSessions.contains(token);
    }
}
