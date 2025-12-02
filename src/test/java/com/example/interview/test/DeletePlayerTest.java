package com.example.interview.test;

import com.example.interview.constant.Role;
import com.example.interview.model.request.DeletePlayerRequest;
import com.example.interview.model.request.GetPlayerRequest;
import com.example.interview.test.dataprovider.DeletePlayerDataProvider;
import com.example.interview.util.PlayerGenerator;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import org.apache.http.HttpStatus;
import org.testng.annotations.Test;

public class DeletePlayerTest extends BaseTest {

    @AllureId("4")
    @Description("Validate that a player can be successfully deleted using editor: {editor} and role: {role}")
    @Test(dataProviderClass = DeletePlayerDataProvider.class, dataProvider = "successDelete")
    public void deleteUser(String editor, String role) {

        var playerRole = PlayerGenerator.generatePlayer(Role.SUPERVISOR.getName(), role);
        var createPlayerRoleResponse = client.createPlayer(playerRole);

        var deletePlayerId = createPlayerRoleResponse.getId();
        addPlayerIdForCleanUp(deletePlayerId);
        var deletePlayerRequest = DeletePlayerRequest.builder()
                .editor(editor)
                .playerId(deletePlayerId)
                .build();

        client.deletePlayer(deletePlayerRequest);

        var getPlayerRequest = GetPlayerRequest.builder()
                .playerId(deletePlayerId)
                .build();
        var getPlayerResponse = client.tryGetPlayer(getPlayerRequest);
        playerValidator.validatePlayerIsAbsent(getPlayerResponse);
        removePlayerIdFromCleanUp(deletePlayerId);
    }

    @AllureId("5")
    @Description("Validate that player deletion is forbidden for editor: {editor} with role: {role}")
    @Test(dataProviderClass = DeletePlayerDataProvider.class, dataProvider = "unsuccessfulDelete")
    public void unsuccessfulDeleteUser(String editor, String role) {

        var playerRole = PlayerGenerator.generatePlayer(Role.SUPERVISOR.getName(), role);
        var createPlayerRoleResponse = client.createPlayer(playerRole);
        addPlayerIdForCleanUp(createPlayerRoleResponse.getId());

        var deletePlayerId = createPlayerRoleResponse.getId();
        var deletePlayerRequest = DeletePlayerRequest.builder()
                .editor(editor)
                .playerId(deletePlayerId)
                .build();

        client.tryDeletePlayer(deletePlayerRequest, HttpStatus.SC_FORBIDDEN);
    }
}
