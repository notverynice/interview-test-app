package com.example.interview.model.request;

import com.example.interview.model.Player;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class PlayerRequest extends Player {
    private String editor;

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public static class Builder {
        private String age;
        private String editor;
        private String gender;
        private String login;
        private String password;
        private String role;
        private String screenName;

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

        public PlayerRequest build() {
            PlayerRequest r = new PlayerRequest();
            r.age = this.age;
            r.editor = this.editor;
            r.gender = this.gender;
            r.login = this.login;
            r.password = this.password;
            r.role = this.role;
            r.screenName = this.screenName;
            return r;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Map<String, Object> toMap() {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.convertValue(this, new TypeReference<Map<String, Object>>() {
        });
        map.remove("editor");
        return map;
    }

    @Override
    public String toString() {
        return "PlayerRequest{" +
                "age='" + age + '\'' +
                ", editor='" + editor + '\'' +
                ", gender='" + gender + '\'' +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", screenName='" + screenName + '\'' +
                '}';
    }
}
