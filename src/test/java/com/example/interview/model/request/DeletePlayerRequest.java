package com.example.interview.model.request;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeletePlayerRequest {
    private String editor;
    private Long playerId;

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public static class Builder {
        private Long playerId;
        private String editor;

        public Builder playerId(Long playerId) {
            this.playerId = playerId;
            return this;
        }

        public Builder editor(String editor) {
            this.editor = editor;
            return this;
        }

        public DeletePlayerRequest build() {
            DeletePlayerRequest req = new DeletePlayerRequest();
            req.playerId = this.playerId;
            req.editor = this.editor;
            return req;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "DeletePlayerRequest{" +
                "editor='" + editor + '\'' +
                ", playerId=" + playerId +
                '}';
    }
}
