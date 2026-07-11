package com.devops.automation.base;

import com.devops.automation.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite
    public void setUp() {
        logger.info("========== CI/CD TEST SUITE STARTING ==========");
        logger.info("Environment : {}",
                ConfigManager.getInstance().get("env", "local"));
        logger.info("Base URL    : {}",
                ConfigManager.getInstance().get("base.url"));
    }
}