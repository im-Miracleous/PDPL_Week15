package com.interceptapp.filter;

import com.interceptapp.core.Request;

public interface Filter {
    boolean execute(Request request);
}
