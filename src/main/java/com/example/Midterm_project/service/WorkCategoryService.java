package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.WorkCategory;
import com.example.Midterm_project.repository.WorkCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WorkCategoryService {

    @Autowired
    private WorkCategoryRepository workCategoryRepository;

    public String save(WorkCategory workCategory) {
        workCategory.setId(null);
        workCategoryRepository.save(workCategory);
        return "Work category saved successfully";
    }

    public List<WorkCategory> getAll() {
        return workCategoryRepository.findAll();
    }

    public Optional<WorkCategory> getById(UUID id) {
        return workCategoryRepository.findById(id);
    }

    public String update(UUID id, WorkCategory workCategory) {
        Optional<WorkCategory> existing = workCategoryRepository.findById(id);
        if (existing.isEmpty()) {
            return "The work category with that id does not exist";
        }
        existing.get().setName(workCategory.getName());
        workCategoryRepository.save(existing.get());
        return "Work category updated successfully";
    }

    public String delete(UUID id) {
        if (!workCategoryRepository.existsById(id)) {
            return "The work category with that id does not exist";
        }
        workCategoryRepository.deleteById(id);
        return "Work category deleted successfully";
    }

    public List<WorkCategory> getUnused() {
        return workCategoryRepository.findUnused();
    }
}
