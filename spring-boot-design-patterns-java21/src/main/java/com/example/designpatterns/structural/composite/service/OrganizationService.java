package com.example.designpatterns.structural.composite.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.structural.composite.dao.OrgUnitRepository;
import com.example.designpatterns.structural.composite.model.OrgUnit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrganizationService {
    private final OrgUnitRepository repository;

    public OrganizationService(OrgUnitRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            OrgUnit company = repository.save(new OrgUnit("Acme Corporation", "COMPANY", "CEO Jane Smith", 5, null));
            OrgUnit eng = repository.save(new OrgUnit("Engineering", "DIVISION", "CTO Bob Jones", 50, company.getId()));
            OrgUnit sales = repository.save(new OrgUnit("Sales", "DIVISION", "VP Alice Brown", 30, company.getId()));
            repository.save(new OrgUnit("Backend Team", "TEAM", "Lead Tom Davis", 15, eng.getId()));
            repository.save(new OrgUnit("Frontend Team", "TEAM", "Lead Sara Lee", 12, eng.getId()));
            repository.save(new OrgUnit("Enterprise Sales", "TEAM", "Lead Mike Wilson", 20, sales.getId()));
        }
    }

    public List<OrgUnit> findAll() { return repository.findAll(); }

    public OrgUnit findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("OrgUnit not found: " + id));
    }

    public OrgUnit getFullHierarchy() {
        List<OrgUnit> all = repository.findAll();
        Map<Long, OrgUnit> byId = all.stream().collect(Collectors.toMap(OrgUnit::getId, u -> u));
        OrgUnit root = null;
        for (OrgUnit unit : all) {
            if (unit.getParentId() == null) { root = unit; }
            else {
                OrgUnit parent = byId.get(unit.getParentId());
                if (parent != null) parent.addChild(unit);
            }
        }
        return root;
    }

    @Transactional
    public OrgUnit add(OrgUnit unit) { return repository.save(unit); }

    public int getTotalHeadcount() {
        OrgUnit root = getFullHierarchy();
        return root != null ? root.getTotalHeadcount() : 0;
    }
}
