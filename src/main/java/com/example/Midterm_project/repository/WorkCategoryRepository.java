package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.WorkCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface WorkCategoryRepository extends JpaRepository<WorkCategory, UUID> {

    @Query("SELECT w FROM WorkCategory w WHERE w.engineers IS EMPTY")
    List<WorkCategory> findUnused();
}
