package com.example.designpatterns.creational.singleton.dao;

import com.example.designpatterns.creational.singleton.model.ConfigEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConfigEntryRepository extends JpaRepository<ConfigEntry, Long> {
    Optional<ConfigEntry> findByConfigKey(String configKey);
    boolean existsByConfigKey(String configKey);
}
