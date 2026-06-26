package com.interceptapp.manager;

import com.interceptapp.core.Request;
import com.interceptapp.filter.Filter;
import com.interceptapp.filter.FilterChain;
import com.interceptapp.target.BackendApplication;

public class FilterManager {
    private FilterChain filterChain;

    public FilterManager(BackendApplication target) {
        filterChain = new FilterChain();
        filterChain.setTarget(target);
    }

    public void setFilter(Filter filter) {
        filterChain.addFilter(filter);
    }

    public void filterRequest(Request request) {
        filterChain.execute(request);
    }
}
