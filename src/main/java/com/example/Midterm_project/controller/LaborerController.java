package com.example.Midterm_project.controller;

import com.example.Midterm_project.entity.Laborer;
import com.example.Midterm_project.service.LaborerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
@RequestMapping("/api/laborers")
public class LaborerController {

    private final LaborerService laborerService;

    public LaborerController(LaborerService laborerService) {
        this.laborerService = laborerService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Laborer laborer) {
        String message = laborerService.save(laborer);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public List<Laborer> getAll() {
        return laborerService.getAll();
    }

    @GetMapping("/by-province")
    public List<Laborer> getByProvince(@RequestParam String province) {
        return laborerService.getByProvince(province);
    }

    @GetMapping("/of-engineer/{engineerId}")
    public ResponseEntity<?> getOfEngineer(@PathVariable UUID engineerId) {
        Optional<List<Laborer>> laborers = laborerService.getOfEngineer(engineerId);
        if (laborers.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The engineer with that id does not exist");
        }
        return ResponseEntity.ok(laborers.get());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Laborer> laborer = laborerService.getById(id);
        if (laborer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The laborer with that id does not exist");
        }
        return ResponseEntity.ok(laborer.get());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Laborer laborer) {
        String message = laborerService.update(id, laborer);
        if (message.equals("The laborer with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = laborerService.delete(id);
        if (message.equals("The laborer with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }
}
