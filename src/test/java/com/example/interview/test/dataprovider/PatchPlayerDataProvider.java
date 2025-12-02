package com.example.interview.test.dataprovider;

import com.example.interview.constant.Role;
import org.testng.annotations.DataProvider;

public class PatchPlayerDataProvider {

    @DataProvider(name = "successfulUpdate")
    public static Object[][] successfulUpdate() {

        return new Object[][]{
                {Role.ADMIN.getName(), Role.ADMIN.getName()},
                {Role.ADMIN.getName(), Role.SUPERVISOR.getName()},
                {Role.ADMIN.getName(), Role.USER.getName()},
                {Role.SUPERVISOR.getName(), Role.USER.getName()}
        };
    }

    @DataProvider(name = "unsuccessfulUpdate")
    public static Object[][] unsuccessfulUpdate() {

        return new Object[][]{
                {Role.SUPERVISOR.getName(), Role.ADMIN.getName()},
                {Role.SUPERVISOR.getName(), Role.SUPERVISOR.getName()},
                {Role.USER.getName(), Role.ADMIN.getName()},
                {Role.USER.getName(), Role.SUPERVISOR.getName()},
                {Role.USER.getName(), Role.USER.getName()}
        };
    }
}
