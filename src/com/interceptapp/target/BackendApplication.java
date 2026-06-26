package com.interceptapp.target;

import com.interceptapp.core.Request;

public class BackendApplication {
    public void execute(Request request) {
        System.out.println("[Backend] Executing business logic for action: '" + request.getAction() + "'");
        System.out.println("[Backend] Result: Successfully retrieved data for " + request.getAction() + ".\n");
    }
}
