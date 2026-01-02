package com.workforce.scheduling.demo.controller;

import com.workforce.scheduling.demo.dto.ApiAccessLogResponse;
import com.workforce.scheduling.demo.service.ApiAccessLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class ApiAccessLogController {

    private final ApiAccessLogService apiAccessLogService;

    public ApiAccessLogController(ApiAccessLogService apiAccessLogService) {
        this.apiAccessLogService = apiAccessLogService;
    }

    @GetMapping
    public ResponseEntity<List<ApiAccessLogResponse>> getRecentLogs() {
        List<ApiAccessLogResponse> logs = apiAccessLogService.getRecentLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ApiAccessLogResponse>> getAllLogs() {
        List<ApiAccessLogResponse> logs = apiAccessLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/ip/{clientIp}")
    public ResponseEntity<List<ApiAccessLogResponse>> getLogsByIp(@PathVariable String clientIp) {
        List<ApiAccessLogResponse> logs = apiAccessLogService.getLogsByClientIp(clientIp);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/method/{method}")
    public ResponseEntity<List<ApiAccessLogResponse>> getLogsByMethod(@PathVariable String method) {
        List<ApiAccessLogResponse> logs = apiAccessLogService.getLogsByHttpMethod(method);
        return ResponseEntity.ok(logs);
    }
}

