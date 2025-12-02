package com.example.interview.model.request;

public class GetPlayerRequest {
    private Long playerId;

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public static class Builder {
        private Long playerId;

        public GetPlayerRequest.Builder playerId(Long playerId) {
            this.playerId = playerId;
            return this;
        }

        public GetPlayerRequest build() {
            GetPlayerRequest req = new GetPlayerRequest();
            req.playerId = this.playerId;
            return req;
        }
    }

    public static GetPlayerRequest.Builder builder() {
        return new GetPlayerRequest.Builder();
    }

    @Override
    public String toString() {
        return "GetPlayerRequest{" +
                "playerId=" + playerId +
                '}';
    }
}
