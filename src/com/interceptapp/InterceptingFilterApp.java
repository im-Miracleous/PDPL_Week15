package com.interceptapp;

import com.interceptapp.client.Client;
import com.interceptapp.core.Request;
import com.interceptapp.db.MockLocalStorage;
import com.interceptapp.filter.AuthenticationFilter;
import com.interceptapp.filter.LoggingFilter;
import com.interceptapp.manager.FilterManager;
import com.interceptapp.target.BackendApplication;

public class InterceptingFilterApp {
    public static void main(String[] args) {
        // 1. Setup the backend target
        BackendApplication backendApp = new BackendApplication();

        // 2. Setup the FilterManager with our target
        FilterManager filterManager = new FilterManager(backendApp);

        // 3. Register the filters (Order matters! Logging first, then Auth)
        filterManager.setFilter(new LoggingFilter());
        filterManager.setFilter(new AuthenticationFilter());

        // 4. Setup the Client
        Client client = new Client();
        client.setFilterManager(filterManager);

        // --- SCENARIO 1: Unauthenticated Request ---
        // User tries to access 'VIEW_PROFILE' without logging in (No Token)
        Request unauthRequest = new Request("VIEW_PROFILE", null);
        client.sendRequest(unauthRequest);

        // --- SCENARIO 2: Login Process (MVP Feature) ---
        // User logs in and receives a token stored in their local context
        String myToken = MockLocalStorage.login("johndoe", "password123");

        // --- SCENARIO 3: Authenticated Request ---
        // User tries to access 'VIEW_PROFILE' again, this time with the valid token
        if (myToken != null) {
            Request authRequest = new Request("VIEW_PROFILE", myToken);
            client.sendRequest(authRequest);

            // Try accessing another protected route
            Request paymentRequest = new Request("PROCESS_PAYMENT", myToken);
            client.sendRequest(paymentRequest);
        }

        // --- SCENARIO 4: Forged/Expired Token Request ---
        Request forgedRequest = new Request("VIEW_ADMIN_DASHBOARD", "TOKEN-FAKE123");
        client.sendRequest(forgedRequest);
    }
}
