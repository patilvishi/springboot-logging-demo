package com.example.logging.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public String process() {
        logger.debug("Debug: Starting process()");
        logger.info("Info: Business logic running");
        try {
            int x = 5 / 0; // Force an error
        } catch (Exception e) {
            logger.error("Error occurred: {}", e.getMessage(), e);
        }
        return "Processing complete";
    }
}
