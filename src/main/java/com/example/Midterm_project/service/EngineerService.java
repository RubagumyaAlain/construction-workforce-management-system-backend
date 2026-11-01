package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.Engineer;
import com.example.Midterm_project.entity.Site;
import com.example.Midterm_project.entity.WorkCategory;
import com.example.Midterm_project.repository.EngineerRepository;
import com.example.Midterm_project.repository.SiteRepository;
import com.example.Midterm_project.repository.WorkCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EngineerService {

    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private WorkCategoryRepository workCategoryRepository;
    @Autowired
    private SiteRepository siteRepository;

    public String save(Engineer engineer) {
        engineer.setId(null);
        engineerRepository.save(engineer);
        return "Engineer saved successfully";
    }

    public List<Engineer> getAll() {
        return engineerRepository.findAll();
    }

    public Optional<Engineer> getById(UUID id) {
        return engineerRepository.findById(id);
    }

    public String update(UUID id, Engineer engineer) {
        Optional<Engineer> existing = engineerRepository.findById(id);
        if (existing.isEmpty()) {
            return "The engineer with that id does not exist";
        }
        Engineer current = existing.get();
        current.setFirstName(engineer.getFirstName());
        current.setLastName(engineer.getLastName());
        current.setEmail(engineer.getEmail());
        current.setSite(engineer.getSite());
        if (engineer.getWorkCategories() != null) {
            current.setWorkCategories(engineer.getWorkCategories());
        }
        engineerRepository.save(current);
        return "Engineer updated successfully";
    }

    public String delete(UUID id) {
        if (!engineerRepository.existsById(id)) {
            return "The engineer with that id does not exist";
        }
        engineerRepository.deleteById(id);
        return "Engineer deleted successfully";
    }

    public List<Engineer> getByWorkCategory(String name) {
        return engineerRepository.findByWorkCategoryName(name);
    }

    public String addWorkCategory(UUID engineerId, UUID workCategoryId) {
        Optional<Engineer> engineer = engineerRepository.findById(engineerId);
        if (engineer.isEmpty()) {
            return "The engineer with that id does not exist";
        }
        Optional<WorkCategory> workCategory = workCategoryRepository.findById(workCategoryId);
        if (workCategory.isEmpty()) {
            return "That work category does not exist";
        }
        if (engineer.get().getWorkCategories().contains(workCategory.get())) {
            return "The engineer already has that work category";
        }
        engineer.get().getWorkCategories().add(workCategory.get());
        engineerRepository.save(engineer.get());
        return "Work category added to the engineer";
    }

    public String changeSite(UUID engineerId, int siteNumber) {
        Optional<Engineer> engineer = engineerRepository.findById(engineerId);
        if (engineer.isEmpty()) {
            return "The engineer with that id does not exist";
        }
        Optional<Site> site = siteRepository.findBySiteNumber(siteNumber);
        if (site.isEmpty()) {
            return "The site with that siteNumber does not exist";
        }
        Site current = engineer.get().getSite();
        boolean alreadyHis = current != null && current.getId().equals(site.get().getId());
        if (!alreadyHis && engineerRepository.existsBySite(site.get())) {
            return "That site is taken by another engineer";
        }
        engineer.get().setSite(site.get());
        engineerRepository.save(engineer.get());
        return "Site changed successfully";
    }
}
