package com.harmonia.repository;

import com.harmonia.entity.StressTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StressTestRepository extends JpaRepository<StressTest, Long> {
    List<StressTest> findByUserId(Long userId);
} 