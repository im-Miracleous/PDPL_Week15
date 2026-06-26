package com.interceptapp.filter;

import com.interceptapp.core.Request;
import com.interceptapp.db.MockLocalStorage;

public class AuthenticationFilter implements Filter {
    @Override
    public boolean execute(Request request) {
        System.out.println("[Filter - Auth] Authenticating request...");

        if (request.getSessionToken() == null || request.getSessionToken().isEmpty()) {
            System.out.println("[Filter - Auth] BLOCKED: No session token provided!\n");
            return false;
        }

        if (MockLocalStorage.validateToken(request.getSessionToken())) {
            System.out.println("[Filter - Auth] SUCCESS: Token is valid.");
            return true;
        } else {
            System.out.println("[Filter - Auth] BLOCKED: Invalid session token!\n");
            return false;
        }
    }
}
