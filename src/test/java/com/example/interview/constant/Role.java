package com.example.interview.constant;

public enum Role {
    ADMIN("admin"),
    SUPERVISOR("supervisor"),
    USER("user");

    private final String name;

    Role(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
