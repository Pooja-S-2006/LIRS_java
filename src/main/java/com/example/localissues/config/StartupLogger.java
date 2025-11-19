package com.example.localissues.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.boot.context.event.ApplicationReadyEvent;

@Component
public class StartupLogger {
    private static final Logger log = LoggerFactory.getLogger(StartupLogger.class);
    private final Environment env;

    public StartupLogger(Environment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logUrls() {
        // local.server.port is the actual port the server bound to
        String port = env.getProperty("local.server.port", env.getProperty("server.port", "8080"));
        String contextPath = env.getProperty("server.servlet.context-path", "");
        if (contextPath.equals("/")) contextPath = "";
        String base = "http://localhost:" + port + contextPath;

        log.info("\n----------------------------------------------------------\n" +
                 "Application is ready!\n" +
                 "Local:    {}\n" +
                 "H2 Console: {}/h2-console\n" +
                 "Profile(s): {}\n" +
                 "----------------------------------------------------------",
                 base, base, String.join(", ", env.getActiveProfiles()));
        System.out.println("\nOpen: " + base + "\nH2:   " + base + "/h2-console\n");
    }
}
