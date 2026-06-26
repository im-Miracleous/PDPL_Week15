package com.interceptapp.core;

public class Request {
    private String action;
    private String sessionToken;

    public Request(String action, String sessionToken) {
        this.action = action;
        this.sessionToken = sessionToken;
    }

    public String getAction() { return action; }
    public String getSessionToken() { return sessionToken; }
}
