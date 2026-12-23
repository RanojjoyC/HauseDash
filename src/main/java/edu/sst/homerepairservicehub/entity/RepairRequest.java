package edu.sst.homerepairservicehub.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class RepairRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    @ElementCollection
    private Set<String> categoryTags = new HashSet<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerProfile owner;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getCategoryTags() { return categoryTags; }
    public void setCategoryTags(Set<String> categoryTags) { this.categoryTags = categoryTags; }
    public CustomerProfile getOwner() { return owner; }
    public void setOwner(CustomerProfile owner) { this.owner = owner; }
}