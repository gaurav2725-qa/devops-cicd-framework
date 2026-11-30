package com.devops.automation.base;

import com.devops.automation.config.ConfigManager;
import com.devops.automation.wiremock.WireMockServerManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite
    public void setUp() {
        WireMockServerManager.startServer();
        logger.info("========== CI/CD TEST SUITE STARTING ==========");
        logger.info("Environment : {}",
                ConfigManager.getInstance().get("env", "local"));
        logger.info("Base URL    : {}",
                ConfigManager.getInstance().get("base.url"));
    }

    @AfterSuite
    public void tearDown() {
        WireMockServerManager.stopServer();
    }
}