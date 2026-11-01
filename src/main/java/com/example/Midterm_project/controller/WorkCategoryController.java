package com.example.Midterm_project.controller;

import com.example.Midterm_project.entity.WorkCategory;
import com.example.Midterm_project.service.WorkCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/work-categories")
public class WorkCategoryController {

    private final WorkCategoryService workCategoryService;

    public WorkCategoryController(WorkCategoryService workCategoryService) {
        this.workCategoryService = workCategoryService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody WorkCategory workCategory) {
        String message = workCategoryService.save(workCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<WorkCategory> getAll() {
        return workCategoryService.getAll();
    }

    @GetMapping("/unused")
    public List<WorkCategory> getUnused() {
        return workCategoryService.getUnused();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<WorkCategory> workCategory = workCategoryService.getById(id);
        if (workCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The work category with that id does not exist");
        }
        return ResponseEntity.ok(workCategory.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody WorkCategory workCategory) {
        String message = workCategoryService.update(id, workCategory);
        if (message.equals("The work category with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = workCategoryService.delete(id);
        if (message.equals("The work category with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }
}
