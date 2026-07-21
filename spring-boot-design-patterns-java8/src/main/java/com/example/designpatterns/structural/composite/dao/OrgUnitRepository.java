package com.example.designpatterns.structural.composite.dao;

import com.example.designpatterns.structural.composite.model.OrgUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrgUnitRepository extends JpaRepository<OrgUnit, Long> {
    List<OrgUnit> findByParentIdIsNull();
    List<OrgUnit> findByParentId(Long parentId);
    List<OrgUnit> findByType(String type);
}
