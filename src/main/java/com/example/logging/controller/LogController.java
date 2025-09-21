package com.example.logging.controller;

import com.example.logging.service.DemoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController {

    private static final Logger logger = LoggerFactory.getLogger(LogController.class);
    private final DemoService demoService;

    public LogController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/log/test")
    public String logTest() {
        logger.info("Received /log/test request");
        return demoService.process();
    }
}
