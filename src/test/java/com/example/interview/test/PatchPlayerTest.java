package com.example.interview.test;

import com.example.interview.constant.Role;
import com.example.interview.model.request.GetPlayerRequest;
import com.example.interview.model.request.UpdatePlayerRequest;
import com.example.interview.test.dataprovider.PatchPlayerDataProvider;
import com.example.interview.util.PlayerGenerator;
import io.qameta.allure.AllureId;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class PatchPlayerTest extends BaseTest {

    @AllureId("9")
    @Description("Validate that a player can be successfully updated using editor: {editor} and role: {role}")
    @Test(dataProviderClass = PatchPlayerDataProvider.class, dataProvider = "successfulUpdate")
    public void successfulPatchPlayer(String editor, String role) {
        var playerRole = PlayerGenerator.generatePlayer(Role.SUPERVISOR.getName(), role);
        var playerRoleResponse = client.createPlayer(playerRole);
        addPlayerIdForCleanUp(playerRoleResponse.getId());

        var updatePlayerRequest = PlayerGenerator.generateUpdatePlayerRequest(editor, playerRoleResponse.getId());
        var updatePlayerResponse = client.patchPlayer(updatePlayerRequest);

        playerValidator.validatePlayer(updatePlayerResponse, playerRoleResponse);
    }

    @AllureId("10")
    @Description("Validate that player update is forbidden for editor: {editor} with role: {role} and original data remains unchanged")
    @Test(dataProviderClass = PatchPlayerDataProvider.class, dataProvider = "unsuccessfulUpdate")
    public void unsuccessfulPatchPlayer(String editor, String role) {
        var playerRole = PlayerGenerator.generatePlayer(Role.SUPERVISOR.getName(), role);
        var playerRoleResponse = client.createPlayer(playerRole);
        addPlayerIdForCleanUp(playerRoleResponse.getId());

        var updatePlayerRequest = PlayerGenerator.generateUpdatePlayerRequest(editor, playerRoleResponse.getId());
        client.tryPatchPlayer(updatePlayerRequest);

        var getPlayerRequest = GetPlayerRequest.builder()
                .playerId(playerRoleResponse.getId())
                .build();
        var getPlayerResponse = client.getPlayer(getPlayerRequest);
        playerValidator.validatePlayer(getPlayerResponse, playerRoleResponse);
    }

    @AllureId("11")
    @Description("Validate that updating a non-existing player returns an empty response")
    @Test
    public void unsuccessfulPatchPlayerWithAbsentPlayerId() {
        var updatePlayerRequest = PlayerGenerator.generateUpdatePlayerRequest(Role.SUPERVISOR.getName(), -1L);
        var updateResponse = client.tryPatchPlayer(updatePlayerRequest);

        playerValidator.validatePlayerIsAbsent(updateResponse);
    }

    @AllureId("12")
    @Description("Validate that player role cannot be changed and remains the same after update attempt")
    @Test
    public void roleIsFinal() {
        var playerRole = PlayerGenerator.generatePlayer(Role.SUPERVISOR.getName(), Role.USER.getName());
        var playerRoleResponse = client.createPlayer(playerRole);
        addPlayerIdForCleanUp(playerRoleResponse.getId());

        var updatePlayerRequest = UpdatePlayerRequest.builder()
                .id(playerRoleResponse.getId())
                .editor(Role.SUPERVISOR.getName())
                .role(Role.SUPERVISOR.getName())
                .build();
        var updateResponse = client.patchPlayer(updatePlayerRequest);

        playerValidator.validatePlayer(updateResponse, playerRoleResponse);
    }
}
