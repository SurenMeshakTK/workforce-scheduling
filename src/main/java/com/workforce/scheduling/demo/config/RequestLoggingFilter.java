package com.workforce.scheduling.demo.config;

import com.workforce.scheduling.demo.entity.ApiAccessLog;
import com.workforce.scheduling.demo.repository.ApiAccessLogRepository;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    private final ApiAccessLogRepository apiAccessLogRepository;

    public RequestLoggingFilter(ApiAccessLogRepository apiAccessLogRepository) {
        this.apiAccessLogRepository = apiAccessLogRepository;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String uri = httpRequest.getRequestURI();
        if (shouldSkipLogging(uri)) {
            chain.doFilter(request, response);
            return;
        }

        long startTime = System.currentTimeMillis();
        LocalDateTime requestTime = LocalDateTime.now();
        String method = httpRequest.getMethod();
        String queryString = httpRequest.getQueryString();
        String fullUrl = queryString != null ? uri + "?" + queryString : uri;
        String clientIp = getClientIp(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");

        logger.info("==> REQUEST: {} {} | IP: {} | Time: {}", method, fullUrl, clientIp, requestTime);

        ApiAccessLog accessLog = new ApiAccessLog();
        accessLog.setHttpMethod(method);
        accessLog.setRequestUrl(uri);
        accessLog.setQueryString(queryString);
        accessLog.setClientIp(clientIp);
        accessLog.setUserAgent(userAgent);
        accessLog.setRequestTime(requestTime);

        try {
            chain.doFilter(request, response);
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            int status = httpResponse.getStatus();
            LocalDateTime responseTime = LocalDateTime.now();

            accessLog.setResponseTime(responseTime);
            accessLog.setStatusCode(status);
            accessLog.setDurationMs(duration);

            try {
                apiAccessLogRepository.save(accessLog);
            } catch (Exception e) {
                logger.error("Failed to save API access log: {}", e.getMessage());
            }

            logger.info("<== RESPONSE: {} {} | Status: {} | Duration: {}ms",
                    method, fullUrl, status, duration);
        }
    }

    private boolean shouldSkipLogging(String uri) {
        return uri.startsWith("/h2-console") ||
               uri.contains("/favicon.ico") ||
               uri.startsWith("/actuator");
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }

        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty()) {
            return xRealIp;
        }

        return request.getRemoteAddr();
    }
}

