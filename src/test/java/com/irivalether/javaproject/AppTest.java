package com.irivalether.javaproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for App.
 */
class AppTest {

    @Test
    void testGetGreeting() {
        App app = new App();
        String greeting = app.getGreeting();
        assertNotNull(greeting, "Greeting should not be null");
        assertEquals("Hello, JavaProject!", greeting, "Greeting message should match");
    }

    @Test
    void testGreetingNotEmpty() {
        App app = new App();
        String greeting = app.getGreeting();
        assertFalse(greeting.isEmpty(), "Greeting should not be empty");
    }

    @Test
    void testGreetingContainsJavaProject() {
        App app = new App();
        String greeting = app.getGreeting();
        assertTrue(greeting.contains("JavaProject"), "Greeting should contain 'JavaProject'");
    }
}
