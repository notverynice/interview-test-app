package com.example.interview.util;

import com.example.interview.configuration.AppValues;
import org.aeonbits.owner.ConfigFactory;

public class AppValuesManager {
    private static final AppValues appValues = ConfigFactory.create(AppValues.class);

    public String getMainUrl() {
        return appValues.mainUrl();
    }
}
