package com.interceptapp.filter;

import com.interceptapp.core.Request;
import com.interceptapp.target.BackendApplication;

import java.util.ArrayList;
import java.util.List;

public class FilterChain {
    private List<Filter> filters = new ArrayList<>();
    private BackendApplication target;

    public void addFilter(Filter filter) {
        filters.add(filter);
    }

    public void setTarget(BackendApplication target) {
        this.target = target;
    }

    public void execute(Request request) {
        // Iterate through all filters
        for (Filter filter : filters) {
            // If any filter returns false, halt the execution chain immediately
            if (!filter.execute(request)) {
                return;
            }
        }
        // If all filters pass, execute the target (Backend)
        target.execute(request);
    }
}
