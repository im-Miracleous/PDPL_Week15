package com.interceptapp.client;

import com.interceptapp.core.Request;
import com.interceptapp.manager.FilterManager;

public class Client {
    private FilterManager filterManager;

    public void setFilterManager(FilterManager filterManager) {
        this.filterManager = filterManager;
    }

    public void sendRequest(Request request) {
        System.out.println(">>> Client sending request: " + request.getAction());
        filterManager.filterRequest(request);
    }
}
