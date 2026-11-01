package com.example.Midterm_project.repository;

import com.example.Midterm_project.entity.Laborer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface LaborerRepository extends JpaRepository<Laborer, UUID> {

    List<Laborer> findByProvinceIgnoreCaseOrderByLastNameAsc(String province);

    @Query("SELECT DISTINCT a.laborer FROM Assignment a WHERE a.engineer.id = :engineerId")
    List<Laborer> findByEngineerId(@Param("engineerId") UUID engineerId);
}
