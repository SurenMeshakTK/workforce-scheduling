package com.workforce.scheduling.demo.controller;

import com.workforce.scheduling.demo.dto.SchedulingResult;
import com.workforce.scheduling.demo.service.SchedulingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scheduling")
public class SchedulingController {

    private final SchedulingService schedulingService;

    public SchedulingController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }

    @PostMapping("/assign")
    public ResponseEntity<SchedulingResult> assignShifts() {
        SchedulingResult result = schedulingService.assignShifts();
        return ResponseEntity.ok(result);
    }
}

