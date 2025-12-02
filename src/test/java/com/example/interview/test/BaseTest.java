package com.example.interview.test;

import com.example.interview.client.PlayerClient;
import com.example.interview.constant.Role;
import com.example.interview.model.request.DeletePlayerRequest;
import com.example.interview.validator.PlayerValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BaseTest {
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected static final PlayerClient client = new PlayerClient();
    protected static final PlayerValidator playerValidator = new PlayerValidator();

    protected final List<Long> playerIds = Collections.synchronizedList(new ArrayList<>());

    protected void addPlayerIdForCleanUp(Long id) {
        playerIds.add(id);
    }

    protected void removePlayerIdFromCleanUp(Long id) {
        playerIds.remove(id);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupPlayers() {
        List<Long> failedToDelete = new ArrayList<>();
        for (Long id : playerIds) {
            DeletePlayerRequest request = DeletePlayerRequest.builder()
                    .editor(Role.SUPERVISOR.getName())
                    .playerId(id)
                    .build();
            try {
                client.deletePlayer(request);
            } catch (Exception e) {
                failedToDelete.add(id);
            }
        }
        if (!failedToDelete.isEmpty()) {
            log.warn("Players were not deleted. ids={}", failedToDelete);
        }
    }
}
