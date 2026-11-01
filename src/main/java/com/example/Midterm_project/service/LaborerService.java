package com.example.Midterm_project.service;

import com.example.Midterm_project.entity.Laborer;
import com.example.Midterm_project.repository.EngineerRepository;
import com.example.Midterm_project.repository.LaborerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LaborerService {

    @Autowired
    private LaborerRepository laborerRepository;
    @Autowired
    private EngineerRepository engineerRepository;

    public String save(Laborer laborer) {
        laborer.setId(null);
        laborerRepository.save(laborer);
        return "Laborer saved successfully";
    }

    public List<Laborer> getAll() {
        return laborerRepository.findAll();
    }

    public Optional<Laborer> getById(UUID id) {
        return laborerRepository.findById(id);
    }

    public String update(UUID id, Laborer laborer) {
        Optional<Laborer> existing = laborerRepository.findById(id);
        if (existing.isEmpty()) {
            return "The laborer with that id does not exist";
        }
        Laborer current = existing.get();
        current.setFirstName(laborer.getFirstName());
        current.setLastName(laborer.getLastName());
        current.setWorkerNumber(laborer.getWorkerNumber());
        current.setProvince(laborer.getProvince());
        current.setPhone(laborer.getPhone());
        laborerRepository.save(current);
        return "Laborer updated successfully";
    }

    public String delete(UUID id) {
        if (!laborerRepository.existsById(id)) {
            return "The laborer with that id does not exist";
        }
        laborerRepository.deleteById(id);
        return "Laborer deleted successfully";
    }

    public List<Laborer> getByProvince(String province) {
        return laborerRepository.findByProvinceIgnoreCaseOrderByLastNameAsc(province);
    }

    public Optional<List<Laborer>> getOfEngineer(UUID engineerId) {
        if (!engineerRepository.existsById(engineerId)) {
            return Optional.empty();
        }
        return Optional.of(laborerRepository.findByEngineerId(engineerId));
    }
}
