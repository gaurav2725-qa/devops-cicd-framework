package com.devops.automation.tests;

import com.devops.automation.base.BaseTest;
import com.devops.automation.client.ApiClient;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Regression Tests")
public class RegressionTest extends BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(RegressionTest.class);

    @Test
    @Story("User Management")
    @Description("Verify user list returns correct total")
    @Severity(SeverityLevel.NORMAL)
    public void testUserListTotal() {
        Response response = ApiClient.get("/users?page=1");

        Assert.assertEquals(response.statusCode(), 200);

        int total = response.jsonPath().getInt("total");
        Assert.assertTrue(total > 0,
                "Total users should be greater than 0");

        logger.info("Total users: {}", total);
    }

    @Test
    @Story("User Management")
    @Description("Verify create user returns 201")
    @Severity(SeverityLevel.NORMAL)
    public void testCreateUser() {
        String body = """
                {
                    "name": "CI Test User",
                    "job": "Senior SDET"
                }
                """;

        Response response = ApiClient.post("/users", body);

        Assert.assertEquals(response.statusCode(), 201,
                "Create user should return 201");

        String name = response.jsonPath().getString("name");
        Assert.assertEquals(name, "CI Test User");

        logger.info("User created in CI pipeline: {}", name);
    }

    @Test
    @Story("Error Handling")
    @Description("Verify 404 for non-existent user")
    @Severity(SeverityLevel.NORMAL)
    public void testNonExistentUser() {
        Response response = ApiClient.get("/users/99999");

        Assert.assertEquals(response.statusCode(), 404,
                "Non-existent user should return 404");

        logger.info("404 correctly returned for non-existent user");
    }
}