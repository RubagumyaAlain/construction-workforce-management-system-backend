package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.Site;
import com.example.Midterm_project.repository.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SiteService {

    @Autowired
    private SiteRepository siteRepository;

    public String save(Site site) {
        site.setId(null);
        siteRepository.save(site);
        return "Site saved successfully";
    }

    public List<Site> getAll() {
        return siteRepository.findAll();
    }

    public Optional<Site> getById(UUID id) {
        return siteRepository.findById(id);
    }

    public String update(UUID id, Site site) {
        Optional<Site> existing = siteRepository.findById(id);
        if (existing.isEmpty()) {
            return "The site with that id does not exist";
        }
        existing.get().setSiteNumber(site.getSiteNumber());
        existing.get().setName(site.getName());
        siteRepository.save(existing.get());
        return "Site updated successfully";
    }

    public String delete(UUID id) {
        if (!siteRepository.existsById(id)) {
            return "The site with that id does not exist";
        }
        siteRepository.deleteById(id);
        return "Site deleted successfully";
    }

    public List<Site> getFreeSites() {
        return siteRepository.findFreeSites();
    }
}
