package com.bmsedge.controller;

import com.bmsedge.analytics.dto.ConsumptionAnalytics;
import com.bmsedge.analytics.dto.ConsumptionRequest;
import com.bmsedge.analytics.entity.ConsumptionRecord;
import com.bmsedge.analytics.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @PostMapping("/consumption")
    public ResponseEntity<?> recordConsumption(@Valid @RequestBody ConsumptionRequest request) {
        return analyticsService.recordConsumption(request);
    }

    @GetMapping("/consumption/item/{itemId}")
    public List<ConsumptionRecord> getItemConsumption(@PathVariable Long itemId) {
        return analyticsService.getConsumptionByItem(itemId);
    }

    @GetMapping("/consumption/recent")
    public List<ConsumptionRecord> getRecentConsumptions(
            @RequestParam(defaultValue = "7") int days) {
        return analyticsService.getRecentConsumptions(days);
    }

    @GetMapping("/consumption/date-range")
    public List<ConsumptionRecord> getConsumptionByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return analyticsService.getConsumptionByDateRange(startDate, endDate);
    }

    @GetMapping("/summary")
    public List<ConsumptionAnalytics> getConsumptionSummary() {
        return analyticsService.getConsumptionSummary();
    }

    @GetMapping("/summary/item/{itemId}")
    public ConsumptionAnalytics getItemAnalytics(@PathVariable Long itemId) {
        return analyticsService.getItemAnalytics(itemId);
    }
}