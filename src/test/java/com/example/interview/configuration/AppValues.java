package com.example.interview.configuration;

import org.aeonbits.owner.Config;

@Config.Sources("classpath:app-values.properties")
public interface AppValues extends Config {
    @Config.Key("main.url")
    String mainUrl();
}
