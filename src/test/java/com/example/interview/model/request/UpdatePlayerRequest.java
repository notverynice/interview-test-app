package com.example.interview.model.request;

import com.example.interview.model.Player;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdatePlayerRequest extends Player {
    private Long id;
    private String editor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public static class Builder {
        private Long id;
        private String age;
        private String editor;
        private String gender;
        private String login;
        private String password;
        private String role;
        private String screenName;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder age(String age) {
            this.age = age;
            return this;
        }

        public Builder editor(String editor) {
            this.editor = editor;
            return this;
        }

        public Builder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public Builder login(String login) {
            this.login = login;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(String role) {
            this.role = role;
            return this;
        }

        public Builder screenName(String screenName) {
            this.screenName = screenName;
            return this;
        }

        public UpdatePlayerRequest build() {
            UpdatePlayerRequest req = new UpdatePlayerRequest();
            req.id = this.id;
            req.age = this.age;
            req.editor = this.editor;
            req.gender = this.gender;
            req.login = this.login;
            req.password = this.password;
            req.role = this.role;
            req.screenName = this.screenName;
            return req;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "UpdatePlayerRequest{" +
                "id=" + id +
                ", age='" + age + '\'' +
                ", editor='" + editor + '\'' +
                ", gender='" + gender + '\'' +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", screenName='" + screenName + '\'' +
                '}';
    }
}
