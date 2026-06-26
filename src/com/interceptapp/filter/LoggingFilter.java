package com.interceptapp.filter;

import com.interceptapp.core.Request;

public class LoggingFilter implements Filter {
    @Override
    public boolean execute(Request request) {
        System.out.println("[Filter - Logging] Incoming request action: '" + request.getAction() + "'");
        return true; // Always passes, as logging shouldn't block the request
    }
}
