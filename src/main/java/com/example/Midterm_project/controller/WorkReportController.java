package com.example.Midterm_project.controller;

import com.example.Midterm_project.entity.WorkReport;
import com.example.Midterm_project.service.WorkReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/work-reports")
public class WorkReportController {

    private final WorkReportService workReportService;

    public WorkReportController(WorkReportService workReportService) {
        this.workReportService = workReportService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody WorkReport workReport, @RequestParam UUID assignmentId) {
        String message = workReportService.save(workReport, assignmentId);
        if (message.equals("The assignment with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.equals("Work reports are only for FINISHED assignments")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<WorkReport> getAll() {
        return workReportService.getAll();
    }

    @GetMapping("/laborer/{workerNumber}")
    public List<WorkReport> getByWorkerNumber(@PathVariable String workerNumber) {
        return workReportService.getByWorkerNumber(workerNumber);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<WorkReport> workReport = workReportService.getById(id);
        if (workReport.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The work report with that id does not exist");
        }
        return ResponseEntity.ok(workReport.get());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = workReportService.delete(id);
        if (message.equals("The work report with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }
}
