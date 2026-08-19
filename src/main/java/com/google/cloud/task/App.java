package com.google.cloud.task;

/**
 * Application entry point for the Google Cloud Task project.
 */
public final class App {

    /** Application name constant. */
    public static final String APP_NAME = "Google Cloud Task";

    /** Application version constant. */
    public static final String APP_VERSION = "1.0.0-SNAPSHOT";

    private App() {
        // Utility class — prevent instantiation
    }

    /**
     * Returns a greeting message with the application name and version.
     *
     * @return formatted greeting string
     */
    public static String getGreeting() {
        return String.format("%s v%s is running.", APP_NAME, APP_VERSION);
    }

    /**
     * Main entry point.
     *
     * @param args command-line arguments (currently unused)
     */
    public static void main(String[] args) {
        System.out.println(getGreeting());
    }
}
