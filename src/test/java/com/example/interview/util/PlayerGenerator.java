package com.example.interview.util;

import com.example.interview.constant.Role;
import com.example.interview.model.request.PlayerRequest;
import com.example.interview.model.request.UpdatePlayerRequest;
import com.github.javafaker.Faker;

public class PlayerGenerator {
    private static final Faker faker = new Faker();

    public static PlayerRequest generatePlayer() {
        return generatePlayer(Role.SUPERVISOR.getName(), Role.USER.getName());
    }

    public static PlayerRequest generatePlayer(String editor, String role) {
        return PlayerRequest.builder()
                .age(String.valueOf(faker.number().numberBetween(17, 61)))
                .editor(editor)
                .gender(faker.demographic().sex())
                .login(faker.name().username())
                .password(faker.internet().password())
                .role(role)
                .screenName(faker.name().firstName())
                .build();
    }

    public static UpdatePlayerRequest generateUpdatePlayerRequest(String editor, long playerId) {
        return UpdatePlayerRequest.builder()
                .id(playerId)
                .editor(editor)
                .age(String.valueOf(faker.number().numberBetween(17, 61)))
                .gender(faker.demographic().sex())
                .login(faker.name().username())
                .password(faker.internet().password())
                .screenName(faker.name().firstName())
                .build();
    }
}
