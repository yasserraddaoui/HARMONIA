package com.harmonia.service;

import com.harmonia.entity.StressTest;
import com.harmonia.entity.User;
import com.harmonia.repository.StressTestRepository;
import com.harmonia.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StressTestService {
    private final StressTestRepository stressTestRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<StressTest> getAllTests() {
        return stressTestRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<StressTest> getTestsByUserId(Long userId) {
        return stressTestRepository.findByUserId(userId);
    }

    @Transactional
    public StressTest createTest(StressTest test, Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            test.setUser(user.get());
        }
        
        // Calculer le score et le résultat
        int score = test.getQuestion1() + test.getQuestion2();
        test.setScore(score);
        
        if (score <= 4) {
            test.setResult("Faible");
        } else if (score <= 6) {
            test.setResult("Modéré");
        } else {
            test.setResult("Élevé");
        }
        
        return stressTestRepository.save(test);
    }

    @Transactional
    public void deleteTest(Long id) {
        stressTestRepository.deleteById(id);
    }
} 