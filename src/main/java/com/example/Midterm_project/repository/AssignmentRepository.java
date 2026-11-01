package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.Assignment;
import com.example.Midterm_project.entity.AssignmentStatus;
import com.example.Midterm_project.entity.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface AssignmentRepository extends JpaRepository<Assignment, UUID> {

    List<Assignment> findByStatusOrderByAssignmentDateAsc(AssignmentStatus status);

    List<Assignment> findByAssignmentDateBetweenOrderByAssignmentDateAsc(LocalDate start, LocalDate end);

    boolean existsByEngineerAndAssignmentDateAndStatusNot(Engineer engineer, LocalDate assignmentDate, AssignmentStatus status);

    @Query("SELECT a.status, COUNT(a) FROM Assignment a GROUP BY a.status")
    List<Object[]> countByStatusGrouped();

    @Modifying
    @Query("UPDATE Assignment a SET a.status = com.example.Midterm_project.entity.AssignmentStatus.CANCELLED "
            + "WHERE a.engineer.id = :engineerId AND a.assignmentDate = :date "
            + "AND a.status <> com.example.Midterm_project.entity.AssignmentStatus.FINISHED")
    int cancelDay(@Param("engineerId") UUID engineerId, @Param("date") LocalDate date);

    long countByAssignmentDate(LocalDate assignmentDate);

    long countByStatus(AssignmentStatus status);
}
