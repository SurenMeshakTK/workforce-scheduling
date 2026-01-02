package com.workforce.scheduling.demo.repository;

import com.workforce.scheduling.demo.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {

    List<Availability> findByEmployeeId(Long employeeId);

    List<Availability> findByEmployeeIdAndDayOfWeek(Long employeeId, DayOfWeek dayOfWeek);
}

