package com.example.interview.client;

import com.example.interview.configuration.AllureRestAssuredFilter;
import com.example.interview.constant.Url;
import com.example.interview.model.request.DeletePlayerRequest;
import com.example.interview.model.request.GetPlayerRequest;
import com.example.interview.model.request.PlayerRequest;
import com.example.interview.model.request.UpdatePlayerRequest;
import com.example.interview.model.response.PlayerListResponse;
import com.example.interview.model.response.PlayerResponse;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import static io.restassured.RestAssured.given;

public class PlayerClient {

    @Step("Create player")
    public PlayerResponse createPlayer(@Param(mode = Parameter.Mode.HIDDEN) PlayerRequest request) {
        return createPlayerRequest(request, HttpStatus.SC_OK).as(PlayerResponse.class);
    }

    @Step("Try to create player")
    public void tryCreatePlayer(@Param(mode = Parameter.Mode.HIDDEN) PlayerRequest request, int expectedStatusCode) {
        createPlayerRequest(request, expectedStatusCode);
    }

    @Step("Delete player")
    public void deletePlayer(@Param(mode = Parameter.Mode.HIDDEN) DeletePlayerRequest request) {
        deletePlayerRequest(request, HttpStatus.SC_NO_CONTENT);
    }

    @Step("Try delete player")
    public void tryDeletePlayer(@Param(mode = Parameter.Mode.HIDDEN) DeletePlayerRequest request, int expectedStatusCode) {
        deletePlayerRequest(request, expectedStatusCode);
    }

    @Step("Get player")
    public PlayerResponse getPlayer(@Param(mode = Parameter.Mode.HIDDEN) GetPlayerRequest request) {
        return getPlayerRequest(request).as(PlayerResponse.class);
    }

    @Step("Try get player")
    public Response tryGetPlayer(@Param(mode = Parameter.Mode.HIDDEN) GetPlayerRequest request) {
        return getPlayerRequest(request);
    }

    @Step("Get all players")
    public PlayerListResponse getAllPlayers() {
        return given()
                .when()
                .filter(new AllureRestAssuredFilter())
                .get(Url.GET_ALL.path())
                .then()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .as(PlayerListResponse.class);
    }

    @Step("Update player")
    public PlayerResponse patchPlayer(@Param(mode = Parameter.Mode.HIDDEN) UpdatePlayerRequest request) {
        return patchPlayerRequest(request).as(PlayerResponse.class);
    }

    @Step("Try update player")
    public Response tryPatchPlayer(@Param(mode = Parameter.Mode.HIDDEN) UpdatePlayerRequest request) {
        return patchPlayerRequest(request);
    }

    private Response createPlayerRequest(PlayerRequest request, int expectedStatusCode) {
        return given()
                .pathParam("editor", request.getEditor())
                .queryParams(request.toMap())
                .filter(new AllureRestAssuredFilter())
                .when()
                .get(Url.CREATE.path())
                .then()
                .statusCode(expectedStatusCode)
                .extract()
                .response();
    }

    private void deletePlayerRequest(DeletePlayerRequest request, int expectedStatusCode) {
        var editor = request.getEditor();
        request.setEditor(null);
        given()
                .pathParam("editor", editor)
                .contentType(ContentType.JSON)
                .filter(new AllureRestAssuredFilter())
                .body(request)
                .when()
                .delete(Url.DELETE.path())
                .then()
                .statusCode(expectedStatusCode);
    }

    private Response getPlayerRequest(GetPlayerRequest request) {
        return given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post(Url.GET.path())
                .then()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .response();
    }

    private Response patchPlayerRequest(UpdatePlayerRequest request) {
        var editor = request.getEditor();
        var id = request.getId();
        request.setEditor(null);
        request.setId(null);
        return given()
                .contentType(ContentType.JSON)
                .pathParam("editor", editor)
                .pathParam("id", id)
                .body(request)
                .when()
                .patch(Url.PATCH.path())
                .then()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .response();
    }
}
