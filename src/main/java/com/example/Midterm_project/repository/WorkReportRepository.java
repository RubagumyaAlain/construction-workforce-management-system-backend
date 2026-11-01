package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.Assignment;
import com.example.Midterm_project.entity.WorkReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface WorkReportRepository extends JpaRepository<WorkReport, UUID> {

    @Query("SELECT d FROM WorkReport d WHERE d.assignment.laborer.workerNumber = :workerNumber ORDER BY d.reportDate DESC")
    List<WorkReport> findByWorkerNumber(@Param("workerNumber") String workerNumber);

    boolean existsByAssignment(Assignment assignment);
}
