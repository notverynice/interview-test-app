package com.example.interview.test;

import com.example.interview.model.request.GetPlayerRequest;
import com.example.interview.util.PlayerGenerator;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class GetPlayerTest extends BaseTest {

    @AllureId("7")
    @Description("Validate that a created player can be retrieved by ID and returned data matches the created player")
    @Test
    public void getPlayerTest() {
        var player = PlayerGenerator.generatePlayer();
        var createPlayerResponse = client.createPlayer(player);
        addPlayerIdForCleanUp(createPlayerResponse.getId());

        var getPlayerRequest = GetPlayerRequest.builder()
                .playerId(createPlayerResponse.getId())
                .build();
        var getPlayerResponse = client.getPlayer(getPlayerRequest);
        playerValidator.validatePlayer(getPlayerResponse, createPlayerResponse);
    }

    @AllureId("8")
    @Description("Validate that requesting a non-existing player returns an empty response")
    @Test
    public void getPlayerIsAbsent() {
        var getPlayerRequest = GetPlayerRequest.builder()
                .playerId(-1L)
                .build();
        var getPlayerResponse = client.tryGetPlayer(getPlayerRequest);
        playerValidator.validatePlayerIsAbsent(getPlayerResponse);
    }
}
