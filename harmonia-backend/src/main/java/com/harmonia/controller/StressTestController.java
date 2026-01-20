package com.harmonia.controller;

import com.harmonia.entity.StressTest;
import com.harmonia.service.StressTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stress-tests")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StressTestController {
    private final StressTestService stressTestService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<StressTest> createTest(@RequestBody StressTest test, @PathVariable Long userId) {
        return ResponseEntity.ok(stressTestService.createTest(test, userId));
    }

    @GetMapping
    public ResponseEntity<List<StressTest>> getAllTests() {
        return ResponseEntity.ok(stressTestService.getAllTests());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<StressTest>> getTestsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(stressTestService.getTestsByUserId(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTest(@PathVariable Long id) {
        stressTestService.deleteTest(id);
        return ResponseEntity.ok().build();
    }
} 