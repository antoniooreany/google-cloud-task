package com.google.cloud.task;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link App}.
 */
class AppTest {

    @Test
    @DisplayName("getGreeting() returns a non-null string containing the app name")
    void greetingShouldContainAppName() {
        String greeting = App.getGreeting();

        assertAll("greeting content",
            () -> assertNotNull(greeting, "Greeting must not be null"),
            () -> assertTrue(greeting.contains(App.APP_NAME),
                    "Greeting must contain the application name"),
            () -> assertTrue(greeting.contains(App.APP_VERSION),
                    "Greeting must contain the application version")
        );
    }

    @Test
    @DisplayName("main() executes without throwing exceptions")
    void mainShouldNotThrow() {
        assertDoesNotThrow(() -> App.main(new String[]{}),
                "main() must not throw any exceptions");
    }
}
