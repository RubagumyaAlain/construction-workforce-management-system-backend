package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.AssignmentStatus;
import com.example.Midterm_project.repository.AssignmentRepository;
import com.example.Midterm_project.repository.EngineerRepository;
import com.example.Midterm_project.repository.LaborerRepository;
import com.example.Midterm_project.repository.SiteRepository;
import com.example.Midterm_project.repository.WorkReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private LaborerRepository laborerRepository;
    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private SiteRepository siteRepository;
    @Autowired
    private AssignmentRepository assignmentRepository;
    @Autowired
    private WorkReportRepository workReportRepository;

    public Map<String, Long> getSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("laborers", laborerRepository.count());
        summary.put("engineers", engineerRepository.count());
        summary.put("freeSites", (long) siteRepository.findFreeSites().size());
        summary.put("assignmentsToday", assignmentRepository.countByAssignmentDate(LocalDate.now()));
        summary.put("planned", assignmentRepository.countByStatus(AssignmentStatus.PLANNED));
        summary.put("reports", workReportRepository.count());
        return summary;
    }
}
