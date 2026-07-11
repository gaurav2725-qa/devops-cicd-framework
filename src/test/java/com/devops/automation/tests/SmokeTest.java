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

@Feature("Smoke Tests")
public class SmokeTest extends BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(SmokeTest.class);

    @Test
    @Story("API Health Check")
    @Description("Verify API is reachable and returns 200")
    @Severity(SeverityLevel.BLOCKER)
    public void testApiIsReachable() {
        Response response = ApiClient.get("/users?page=1");

        Assert.assertEquals(response.statusCode(), 200,
                "API should return 200");

        logger.info("API health check passed — status: {}",
                response.statusCode());
    }

    @Test
    @Story("API Health Check")
    @Description("Verify API response time is acceptable")
    @Severity(SeverityLevel.CRITICAL)
    public void testApiResponseTime() {
        Response response = ApiClient.get("/users/1");

        long responseTime = response.time();
        Assert.assertTrue(responseTime < 5000,
                "Response time should be under 5 seconds");

        logger.info("Response time: {}ms", responseTime);
    }

    @Test
    @Story("Data Validation")
    @Description("Verify user data structure is correct")
    @Severity(SeverityLevel.CRITICAL)
    public void testUserDataStructure() {
        Response response = ApiClient.get("/users/2");

        Assert.assertEquals(response.statusCode(), 200);

        String email = response.jsonPath()
                .getString("data.email");
        int id = response.jsonPath()
                .getInt("data.id");

        Assert.assertNotNull(email, "Email should not be null");
        Assert.assertEquals(id, 2, "User ID should be 2");

        logger.info("User data validated — id: {}, email: {}",
                id, email);
    }
}