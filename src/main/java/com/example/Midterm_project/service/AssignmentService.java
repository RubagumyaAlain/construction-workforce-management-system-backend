package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.Assignment;
import com.example.Midterm_project.entity.AssignmentStatus;
import com.example.Midterm_project.entity.Engineer;
import com.example.Midterm_project.entity.Laborer;
import com.example.Midterm_project.repository.AssignmentRepository;
import com.example.Midterm_project.repository.EngineerRepository;
import com.example.Midterm_project.repository.LaborerRepository;
import com.example.Midterm_project.repository.WorkReportRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;
    @Autowired
    private LaborerRepository laborerRepository;
    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private WorkReportRepository workReportRepository;

    public String save(Assignment assignment) {
        if (assignment.getAssignmentDate() == null) {
            return "Assignment date is required";
        }
        if (assignment.getAssignmentDate().isBefore(LocalDate.now())) {
            return "Assignment date cannot be in the past";
        }
        if (assignment.getLaborer() == null || assignment.getLaborer().getId() == null) {
            return "The laborer with that id does not exist";
        }
        if (assignment.getEngineer() == null || assignment.getEngineer().getId() == null) {
            return "The engineer with that id does not exist";
        }
        Optional<Laborer> laborer = laborerRepository.findById(assignment.getLaborer().getId());
        if (laborer.isEmpty()) {
            return "The laborer with that id does not exist";
        }
        Optional<Engineer> engineer = engineerRepository.findById(assignment.getEngineer().getId());
        if (engineer.isEmpty()) {
            return "The engineer with that id does not exist";
        }
        if (assignmentRepository.existsByEngineerAndAssignmentDateAndStatusNot(
                engineer.get(), assignment.getAssignmentDate(), AssignmentStatus.CANCELLED)) {
            return "Engineer already has an assignment on that date";
        }
        assignment.setId(null);
        assignment.setLaborer(laborer.get());
        assignment.setEngineer(engineer.get());
        assignment.setStatus(AssignmentStatus.PLANNED);
        assignmentRepository.save(assignment);
        return "Assignment saved successfully";
    }

    public List<Assignment> getAll() {
        return assignmentRepository.findAll();
    }

    public Optional<Assignment> getById(UUID id) {
        return assignmentRepository.findById(id);
    }

    public String update(UUID id, Assignment assignment) {
        Optional<Assignment> existing = assignmentRepository.findById(id);
        if (existing.isEmpty()) {
            return "The assignment with that id does not exist";
        }
        Assignment current = existing.get();
        current.setAssignmentDate(assignment.getAssignmentDate());
        current.setTask(assignment.getTask());
        current.setLaborer(assignment.getLaborer());
        current.setEngineer(assignment.getEngineer());
        assignmentRepository.save(current);
        return "Assignment updated successfully";
    }

    public String delete(UUID id) {
        Optional<Assignment> existing = assignmentRepository.findById(id);
        if (existing.isEmpty()) {
            return "The assignment with that id does not exist";
        }
        if (workReportRepository.existsByAssignment(existing.get())) {
            return "That assignment has work reports, delete them first";
        }
        assignmentRepository.deleteById(id);
        return "Assignment deleted successfully";
    }

    public List<Assignment> getByStatus(AssignmentStatus status) {
        return assignmentRepository.findByStatusOrderByAssignmentDateAsc(status);
    }

    public List<Assignment> getBetween(LocalDate start, LocalDate end) {
        return assignmentRepository.findByAssignmentDateBetweenOrderByAssignmentDateAsc(start, end);
    }

    public String changeStatus(UUID id, AssignmentStatus newStatus) {
        Optional<Assignment> existing = assignmentRepository.findById(id);
        if (existing.isEmpty()) {
            return "The assignment with that id does not exist";
        }
        Assignment assignment = existing.get();
        AssignmentStatus current = assignment.getStatus();
        boolean allowed = false;
        if (current == AssignmentStatus.PLANNED) {
            allowed = newStatus == AssignmentStatus.IN_PROGRESS || newStatus == AssignmentStatus.CANCELLED;
        } else if (current == AssignmentStatus.IN_PROGRESS) {
            allowed = newStatus == AssignmentStatus.FINISHED || newStatus == AssignmentStatus.CANCELLED;
        }
        if (!allowed) {
            return "Cannot change status from " + current + " to " + newStatus;
        }
        assignment.setStatus(newStatus);
        assignmentRepository.save(assignment);
        return "Assignment status updated successfully";
    }

    public List<Object[]> countByStatus() {
        return assignmentRepository.countByStatusGrouped();
    }

    @Transactional
    public String cancelDay(UUID engineerId, LocalDate date) {
        int count = assignmentRepository.cancelDay(engineerId, date);
        return count + " assignments cancelled";
    }

    public Page<Assignment> getPage(Pageable pageable) {
        return assignmentRepository.findAll(pageable);
    }
}
