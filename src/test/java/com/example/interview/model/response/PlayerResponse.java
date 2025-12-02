package com.example.interview.model.response;

import com.example.interview.model.Player;

public class PlayerResponse extends Player {
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "PlayerResponse{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", screenName='" + screenName + '\'' +
                ", gender='" + gender + '\'' +
                ", age='" + age + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
