package com.workforce.scheduling.demo.repository;

import com.workforce.scheduling.demo.entity.ApiAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ApiAccessLogRepository extends JpaRepository<ApiAccessLog, Long> {

    List<ApiAccessLog> findByClientIp(String clientIp);

    List<ApiAccessLog> findByHttpMethod(String httpMethod);

    List<ApiAccessLog> findTop100ByOrderByRequestTimeDesc();
}
