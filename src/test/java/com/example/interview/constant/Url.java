package com.example.interview.constant;

import com.example.interview.util.AppValuesManager;

public enum Url {
    CREATE("/player/create/{editor}"),
    DELETE("/player/delete/{editor}"),
    GET("/player/get"),
    GET_ALL("/player/get/all"),
    PATCH("/player/update/{editor}/{id}");

    private final String path;
    private final AppValuesManager appValuesManager = new AppValuesManager();

    Url(String path) {
        this.path = path;
    }

    public String path() {
        return appValuesManager.getMainUrl() + path;
    }
}
