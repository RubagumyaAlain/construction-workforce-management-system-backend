package com.example.Midterm_project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "assignment")
public class Assignment {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalDate assignmentDate;

    @Enumerated(EnumType.STRING)
    private AssignmentStatus status;

    private String task;

    @ManyToOne
    @JoinColumn(name = "laborer_id")
    private Laborer laborer;

    @ManyToOne
    @JoinColumn(name = "engineer_id")
    private Engineer engineer;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getAssignmentDate() {
        return assignmentDate;
    }

    public void setAssignmentDate(LocalDate assignmentDate) {
        this.assignmentDate = assignmentDate;
    }

    public AssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AssignmentStatus status) {
        this.status = status;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Laborer getLaborer() {
        return laborer;
    }

    public void setLaborer(Laborer laborer) {
        this.laborer = laborer;
    }

    public Engineer getEngineer() {
        return engineer;
    }

    public void setEngineer(Engineer engineer) {
        this.engineer = engineer;
    }
}
