package com.example.interview.test;

import com.example.interview.model.request.GetPlayerRequest;
import com.example.interview.test.dataprovider.CreatePlayerDataProvider;
import com.example.interview.util.PlayerGenerator;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import org.apache.http.HttpStatus;
import org.testng.annotations.Test;

public class CreatePlayerTest extends BaseTest {

    @AllureId("1")
    @Description("Validate that a player can be successfully created using editor: {editor} and role: {role}")
    @Test(dataProviderClass = CreatePlayerDataProvider.class, dataProvider = "successCreation")
    public void createPlayerSuccess(String editor, String role) {
        var createRequest = PlayerGenerator.generatePlayer(editor, role);
        var createResponse = client.createPlayer(createRequest);
        addPlayerIdForCleanUp(createResponse.getId());
        playerValidator.validatePlayer(createRequest, createResponse);
    }

    @AllureId("2")
    @Description("Validate that player creation is forbidden for editor: {editor} with role: {role}")
    @Test(dataProviderClass = CreatePlayerDataProvider.class, dataProvider = "unsuccessfulCreation")
    public void createPlayerUnsuccessful(String editor, String role) {
        var createRequest = PlayerGenerator.generatePlayer(editor, role);
        client.tryCreatePlayer(createRequest, HttpStatus.SC_FORBIDDEN);
    }

    @AllureId("3")
    @Description("Validate that creating a player with an existing login is rejected and the original player remains unchanged")
    @Test
    public void createPlayerSameLogin() {
        var createRequest1 = PlayerGenerator.generatePlayer();

        var createResponse1 = client.createPlayer(createRequest1);
        addPlayerIdForCleanUp(createResponse1.getId());

        var createRequest2 = PlayerGenerator.generatePlayer();
        createRequest2.setLogin(createRequest1.getLogin());

        client.tryCreatePlayer(createRequest2, HttpStatus.SC_BAD_REQUEST);

        var getPlayerRequest = GetPlayerRequest.builder()
                .playerId(createResponse1.getId())
                .build();
        var getPlayerResponse = client.getPlayer(getPlayerRequest);

        playerValidator.validatePlayer(getPlayerResponse, createResponse1);
    }
}
