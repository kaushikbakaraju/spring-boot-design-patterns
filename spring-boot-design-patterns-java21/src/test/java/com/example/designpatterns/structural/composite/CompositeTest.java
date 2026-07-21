package com.example.designpatterns.structural.composite;

import com.example.designpatterns.structural.composite.model.OrgUnit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompositeTest {
    @Test
    void totalHeadcountIncludesChildren() {
        OrgUnit company = new OrgUnit("Corp", "COMPANY", "CEO", 5, null);
        OrgUnit division = new OrgUnit("Eng", "DIVISION", "CTO", 10, 1L);
        OrgUnit team = new OrgUnit("Backend", "TEAM", "Lead", 8, 2L);
        division.addChild(team);
        company.addChild(division);
        assertEquals(23, company.getTotalHeadcount());
    }

    @Test
    void leafNodeReturnsOwnCount() {
        OrgUnit team = new OrgUnit("QA", "TEAM", "QA Lead", 5, 1L);
        assertEquals(5, team.getTotalHeadcount());
    }

    @Test
    void addChildModifiesChildren() {
        OrgUnit parent = new OrgUnit("Parent", "DIV", "Head", 3, null);
        OrgUnit child = new OrgUnit("Child", "TEAM", "Lead", 7, 1L);
        parent.addChild(child);
        assertEquals(1, parent.getChildren().size());
        assertEquals(10, parent.getTotalHeadcount());
    }
}
