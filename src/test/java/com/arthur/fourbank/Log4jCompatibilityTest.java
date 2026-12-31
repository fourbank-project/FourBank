package com.arthur.fourbank;

import org.apache.logging.log4j.core.LoggerContext;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Log4jCompatibilityTest {

    @Test
    void startsTheDeclaredCoreWithTheResolvedApi() {
        // Spring starts with Logback even when the Log4j API and Core are incompatible.
        try (LoggerContext context = new LoggerContext("compatibility")) {
            context.start();
            assertTrue(context.isStarted());
        }
    }
}
