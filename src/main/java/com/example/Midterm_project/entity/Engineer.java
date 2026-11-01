package com.example.Midterm_project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "engineer")
public class Engineer {

    @Id
    @GeneratedValue
    private UUID id;

    private String firstName;

    private String lastName;

    private String email;

    @ManyToOne
    @JoinColumn(name = "site_id", nullable = true)
    private Site site;

    @ManyToMany
    @JoinTable(name = "engineer_work_category")
    private List<WorkCategory> workCategories = new ArrayList<>();

    public UUID getId() { 
        return id; 
    }
    public void setId(UUID id) { 
        this.id = id; 
    }
    public String getFirstName() { 
        return firstName; 
    }
    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }
    public String getLastName(){
         return lastName; 
    }
    public void setLastName(String lastName) {
         this.lastName = lastName; 
    }
    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public Site getSite() { 
        return site; 
    }
    public void setSite(Site site) { 
        this.site = site; 
    }
    public List<WorkCategory> getWorkCategories() { 
        return workCategories; 
    }
    public void setWorkCategories(List<WorkCategory> workCategories) { 
        this.workCategories = workCategories; 
    }
}
