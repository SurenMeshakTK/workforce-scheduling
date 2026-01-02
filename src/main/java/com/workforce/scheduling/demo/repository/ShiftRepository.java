package com.workforce.scheduling.demo.repository;

import com.workforce.scheduling.demo.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShiftRepository extends JpaRepository<Shift, Long> {

    List<Shift> findByAssignedEmployeeIsNull();

    @Query("SELECT s FROM Shift s WHERE s.assignedEmployee.id = :employeeId AND " +
           "((s.startTime BETWEEN :start AND :end) OR (s.endTime BETWEEN :start AND :end) OR " +
           "(s.startTime <= :start AND s.endTime >= :end))")
    List<Shift> findOverlappingShifts(@Param("employeeId") Long employeeId,
                                      @Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);

    @Query("SELECT s FROM Shift s WHERE s.assignedEmployee.id = :employeeId AND " +
           "s.startTime >= :weekStart AND s.endTime <= :weekEnd")
    List<Shift> findEmployeeShiftsInWeek(@Param("employeeId") Long employeeId,
                                         @Param("weekStart") LocalDateTime weekStart,
                                         @Param("weekEnd") LocalDateTime weekEnd);

    List<Shift> findByAssignedEmployeeIsNotNull();
}
