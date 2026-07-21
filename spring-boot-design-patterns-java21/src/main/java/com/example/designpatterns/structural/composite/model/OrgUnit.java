package com.example.designpatterns.structural.composite.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "org_units")
public class OrgUnit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type;
    private String head;
    private Long parentId;
    private int employeeCount;

    @Transient
    private List<OrgUnit> children = new ArrayList<>();

    public OrgUnit() {}
    public OrgUnit(String name, String type, String head, int employeeCount, Long parentId) {
        this.name = name; this.type = type; this.head = head;
        this.employeeCount = employeeCount; this.parentId = parentId;
    }

    public int getTotalHeadcount() {
        int total = this.employeeCount;
        for (OrgUnit child : children) total += child.getTotalHeadcount();
        return total;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getHead() { return head; }
    public void setHead(String head) { this.head = head; }
    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }
    public int getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(int employeeCount) { this.employeeCount = employeeCount; }
    public List<OrgUnit> getChildren() { return children; }
    public void addChild(OrgUnit child) { this.children.add(child); }
}
