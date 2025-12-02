package com.example.interview.validator;

import com.example.interview.model.request.PlayerRequest;
import com.example.interview.model.response.PlayerListResponse;
import com.example.interview.model.response.PlayerResponse;
import io.restassured.response.Response;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;

public class PlayerValidator {

    public void validatePlayer(PlayerRequest request, PlayerResponse response) {
        Assert.assertEquals(request, response, "Player data does not match expected values");
    }

    public void validatePlayer(PlayerResponse actual, PlayerResponse expected) {
        Assert.assertEquals(actual, expected, "Player data does not match expected values");
    }

    public void validatePlayerIsAbsent(Response getResponse) {
        Assert.assertTrue(StringUtils.isBlank(getResponse.getBody().asString()), "Expected player to be absent, but response body is not empty");
    }

    public void validatePlayersQty(PlayerListResponse playerListResponse, int expectedPlayerQty) {
        Assert.assertEquals(playerListResponse.getPlayers().size(), expectedPlayerQty, "Unexpected number of players returned");
    }
}
