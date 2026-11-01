package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.Engineer;
import com.example.Midterm_project.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface EngineerRepository extends JpaRepository<Engineer, UUID> {

    @Query("SELECT DISTINCT e FROM Engineer e JOIN e.workCategories c WHERE LOWER(c.name) = LOWER(:name)")
    List<Engineer> findByWorkCategoryName(@Param("name") String name);

    boolean existsBySite(Site site);
}
