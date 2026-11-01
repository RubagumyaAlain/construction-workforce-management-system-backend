package com.example.Midterm_project.controller;

import com.example.Midterm_project.entity.Assignment;
import com.example.Midterm_project.entity.AssignmentStatus;
import com.example.Midterm_project.service.AssignmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private static final String NOT_FOUND_MESSAGE = "The assignment with that id does not exist";

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Assignment assignment) {
        String message = assignmentService.save(assignment);
        if (message.equals("Assignment date cannot be in the past")
                || message.equals("Assignment date is required")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
        if (message.endsWith("does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.equals("Engineer already has an assignment on that date")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Assignment> getAll() {
        return assignmentService.getAll();
    }

    @GetMapping("/by-status")
    public List<Assignment> getByStatus(@RequestParam AssignmentStatus status) {
        return assignmentService.getByStatus(status);
    }

    @GetMapping("/between")
    public List<Assignment> getBetween(@RequestParam String start, @RequestParam String end) {
        return assignmentService.getBetween(LocalDate.parse(start), LocalDate.parse(end));
    }

    @GetMapping("/stats/by-status")
    public List<Object[]> countByStatus() {
        return assignmentService.countByStatus();
    }

    @GetMapping("/page")
    public Page<Assignment> getPage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "assignmentDate,asc") String sort) {
        String[] parts = sort.split(",");
        Sort.Direction direction = Sort.Direction.ASC;
        if (parts.length > 1 && parts[1].trim().equalsIgnoreCase("desc")) {
            direction = Sort.Direction.DESC;
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, parts[0].trim()));
        return assignmentService.getPage(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Assignment> assignment = assignmentService.getById(id);
        if (assignment.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(NOT_FOUND_MESSAGE);
        }
        return ResponseEntity.ok(assignment.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Assignment assignment) {
        String message = assignmentService.update(id, assignment);
        if (message.equals(NOT_FOUND_MESSAGE)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = assignmentService.delete(id);
        if (message.equals(NOT_FOUND_MESSAGE)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.equals("That assignment has work reports, delete them first")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<String> changeStatus(@PathVariable UUID id, @RequestParam AssignmentStatus status) {
        String message = assignmentService.changeStatus(id, status);
        if (message.equals(NOT_FOUND_MESSAGE)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.startsWith("Cannot change status")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID engineerId, @RequestParam String date) {
        String message = assignmentService.cancelDay(engineerId, LocalDate.parse(date));
        return ResponseEntity.ok(message);
    }
}
