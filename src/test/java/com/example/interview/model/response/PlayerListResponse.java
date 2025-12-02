package com.example.interview.model.response;

import java.util.List;

public class PlayerListResponse {
    private List<PlayerResponse> players;

    public List<PlayerResponse> getPlayers() {
        return players;
    }

    public void setPlayers(List<PlayerResponse> players) {
        this.players = players;
    }

    @Override
    public String toString() {
        return "PlayerListResponse{" +
                "players=" + players +
                '}';
    }
}
