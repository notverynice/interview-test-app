package com.example.interview.test.dataprovider;

import com.example.interview.constant.Role;
import org.testng.annotations.DataProvider;

public class DeletePlayerDataProvider {

    @DataProvider(name = "successDelete")
    public static Object[][] successDelete() {

        return new Object[][]{
                {Role.ADMIN.getName(), Role.SUPERVISOR.getName()},
                {Role.ADMIN.getName(), Role.USER.getName()},
                {Role.ADMIN.getName(), Role.ADMIN.getName()},
                {Role.SUPERVISOR.getName(), Role.USER.getName()}
        };
    }

    @DataProvider(name = "unsuccessfulDelete")
    public static Object[][] unsuccessfulDelete() {

        return new Object[][]{
                {Role.SUPERVISOR.getName(), Role.ADMIN.getName()},
                {Role.SUPERVISOR.getName(), Role.SUPERVISOR.getName()},
                {Role.USER.getName(), Role.ADMIN.getName()},
                {Role.USER.getName(), Role.SUPERVISOR.getName()},
                {Role.USER.getName(), Role.USER.getName()}
        };
    }
}
