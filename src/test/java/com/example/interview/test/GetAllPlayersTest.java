package com.example.interview.test;

import com.example.interview.util.PlayerGenerator;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import java.util.Objects;

public class GetAllPlayersTest extends BaseTest {

    @AllureId("6")
    @Description("Validate that a newly created player appears in the full players list and total players count increases by one")
    @Test
    @SuppressWarnings("OptionalGetWithoutIsPresent")
    public void getAllPlayersTest() {
        var getAllPlayersResponse1 = client.getAllPlayers();
        var playersQty = getAllPlayersResponse1.getPlayers().size();

        var player = PlayerGenerator.generatePlayer();
        var createPlayerResponse = client.createPlayer(player);
        addPlayerIdForCleanUp(createPlayerResponse.getId());

        var getAllPlayersResponse2 = client.getAllPlayers();
        var actualPlayer = getAllPlayersResponse2.getPlayers().stream()
                .filter(p -> Objects.equals(p.getId(), createPlayerResponse.getId()))
                .findFirst()
                .get();

        playerValidator.validatePlayer(actualPlayer, createPlayerResponse);
        playerValidator.validatePlayersQty(getAllPlayersResponse2, playersQty + 1);
    }
}
