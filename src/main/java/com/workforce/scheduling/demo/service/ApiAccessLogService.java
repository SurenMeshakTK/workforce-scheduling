package com.workforce.scheduling.demo.service;

import com.workforce.scheduling.demo.dto.ApiAccessLogResponse;
import com.workforce.scheduling.demo.entity.ApiAccessLog;
import com.workforce.scheduling.demo.repository.ApiAccessLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ApiAccessLogService {

    private final ApiAccessLogRepository apiAccessLogRepository;

    public ApiAccessLogService(ApiAccessLogRepository apiAccessLogRepository) {
        this.apiAccessLogRepository = apiAccessLogRepository;
    }

    public List<ApiAccessLogResponse> getRecentLogs() {
        return apiAccessLogRepository.findTop100ByOrderByRequestTimeDesc().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ApiAccessLogResponse> getAllLogs() {
        return apiAccessLogRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ApiAccessLogResponse> getLogsByClientIp(String clientIp) {
        return apiAccessLogRepository.findByClientIp(clientIp).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ApiAccessLogResponse> getLogsByHttpMethod(String method) {
        return apiAccessLogRepository.findByHttpMethod(method.toUpperCase()).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ApiAccessLogResponse mapToResponse(ApiAccessLog log) {
        return new ApiAccessLogResponse(
                log.getId(),
                log.getHttpMethod(),
                log.getRequestUrl(),
                log.getQueryString(),
                log.getClientIp(),
                log.getUserAgent(),
                log.getRequestTime(),
                log.getResponseTime(),
                log.getStatusCode(),
                log.getDurationMs()
        );
    }
}
