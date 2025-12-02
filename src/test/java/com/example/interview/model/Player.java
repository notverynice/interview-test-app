package com.example.interview.model;

import java.util.Objects;

public class Player {
    protected String age;
    protected String gender;
    protected String login;
    protected String password;
    protected String role;
    protected String screenName;

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false;

        Player player = (Player) o;

        if (!Objects.equals(age, player.age)) return false;
        if (!Objects.equals(gender, player.gender)) return false;
        if (!Objects.equals(login, player.login)) return false;
        if (!Objects.equals(password, player.password)) return false;
        if (!Objects.equals(role, player.role)) return false;
        return Objects.equals(screenName, player.screenName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, gender, login, password, role, screenName);
    }
}
