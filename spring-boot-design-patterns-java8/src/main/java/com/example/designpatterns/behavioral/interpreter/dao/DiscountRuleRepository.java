package com.example.designpatterns.behavioral.interpreter.dao;

import com.example.designpatterns.behavioral.interpreter.model.DiscountRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DiscountRuleRepository extends JpaRepository<DiscountRule, Long> {
    List<DiscountRule> findByActive(boolean active);
}
