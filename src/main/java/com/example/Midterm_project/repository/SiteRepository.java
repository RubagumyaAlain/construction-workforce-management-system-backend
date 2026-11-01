package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SiteRepository extends JpaRepository<Site, UUID> {

    @Query("SELECT l FROM Site l WHERE NOT EXISTS (SELECT p FROM Engineer p WHERE p.site = l) ORDER BY l.siteNumber")
    List<Site> findFreeSites();

    Optional<Site> findBySiteNumber(int siteNumber);
}
