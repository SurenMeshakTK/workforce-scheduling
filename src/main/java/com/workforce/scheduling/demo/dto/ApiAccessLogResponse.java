package com.workforce.scheduling.demo.dto;

import java.time.LocalDateTime;

public class ApiAccessLogResponse {

    private Long id;
    private String httpMethod;
    private String requestUrl;
    private String queryString;
    private String clientIp;
    private String userAgent;
    private LocalDateTime requestTime;
    private LocalDateTime responseTime;
    private Integer statusCode;
    private Long durationMs;

    public ApiAccessLogResponse() {
    }

    public ApiAccessLogResponse(Long id, String httpMethod, String requestUrl, String queryString,
                                 String clientIp, String userAgent, LocalDateTime requestTime,
                                 LocalDateTime responseTime, Integer statusCode, Long durationMs) {
        this.id = id;
        this.httpMethod = httpMethod;
        this.requestUrl = requestUrl;
        this.queryString = queryString;
        this.clientIp = clientIp;
        this.userAgent = userAgent;
        this.requestTime = requestTime;
        this.responseTime = responseTime;
        this.statusCode = statusCode;
        this.durationMs = durationMs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public String getRequestUrl() {
        return requestUrl;
    }

    public void setRequestUrl(String requestUrl) {
        this.requestUrl = requestUrl;
    }

    public String getQueryString() {
        return queryString;
    }

    public void setQueryString(String queryString) {
        this.queryString = queryString;
    }

    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(LocalDateTime requestTime) {
        this.requestTime = requestTime;
    }

    public LocalDateTime getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(LocalDateTime responseTime) {
        this.responseTime = responseTime;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }
}

