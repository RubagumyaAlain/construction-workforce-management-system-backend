package com.example.Midterm_project.controller;

import com.example.Midterm_project.entity.Engineer;
import com.example.Midterm_project.service.EngineerService;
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

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Engineer engineer) {
        String message = engineerService.save(engineer);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Engineer> getAll() {
        return engineerService.getAll();
    }

    @GetMapping("/by-work-category")
    public List<Engineer> getByWorkCategory(@RequestParam String name) {
        return engineerService.getByWorkCategory(name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Engineer> engineer = engineerService.getById(id);
        if (engineer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The engineer with that id does not exist");
        }
        return ResponseEntity.ok(engineer.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Engineer engineer) {
        String message = engineerService.update(id, engineer);
        if (message.equals("The engineer with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = engineerService.delete(id);
        if (message.equals("The engineer with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @PutMapping("/{engineerId}/work-categories/{workCategoryId}")
    public ResponseEntity<String> addWorkCategory(@PathVariable UUID engineerId, @PathVariable UUID workCategoryId) {
        String message = engineerService.addWorkCategory(engineerId, workCategoryId);
        if (message.equals("The engineer with that id does not exist")
                || message.equals("That work category does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.equals("The engineer already has that work category")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @PatchMapping("/{engineerId}/site")
    public ResponseEntity<String> changeSite(@PathVariable UUID engineerId, @RequestParam int siteNumber) {
        String message = engineerService.changeSite(engineerId, siteNumber);
        if (message.equals("The engineer with that id does not exist")
                || message.equals("The site with that siteNumber does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (message.equals("That site is taken by another engineer")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        }
        return ResponseEntity.ok(message);
    }
}
