package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.Assignment;
import com.example.Midterm_project.entity.AssignmentStatus;
import com.example.Midterm_project.entity.WorkReport;
import com.example.Midterm_project.repository.AssignmentRepository;
import com.example.Midterm_project.repository.WorkReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WorkReportService {

    @Autowired
    private WorkReportRepository workReportRepository;
    @Autowired
    private AssignmentRepository assignmentRepository;

    public String save(WorkReport workReport, UUID assignmentId) {
        Optional<Assignment> assignment = assignmentRepository.findById(assignmentId);
        if (assignment.isEmpty()) {
            return "The assignment with that id does not exist";
        }
        if (assignment.get().getStatus() != AssignmentStatus.FINISHED) {
            return "Work reports are only for FINISHED assignments";
        }
        workReport.setId(null);
        workReport.setReportDate(LocalDate.now());
        workReport.setAssignment(assignment.get());
        workReportRepository.save(workReport);
        return "Work report saved successfully";
    }

    public List<WorkReport> getAll() {
        return workReportRepository.findAll();
    }

    public Optional<WorkReport> getById(UUID id) {
        return workReportRepository.findById(id);
    }

    public List<WorkReport> getByWorkerNumber(String workerNumber) {
        return workReportRepository.findByWorkerNumber(workerNumber);
    }

    public String delete(UUID id) {
        if (!workReportRepository.existsById(id)) {
            return "The work report with that id does not exist";
        }
        workReportRepository.deleteById(id);
        return "Work report deleted successfully";
    }
}
