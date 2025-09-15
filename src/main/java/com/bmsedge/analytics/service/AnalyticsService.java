package com.bmsedge.analytics.service;

import com.bmsedge.analytics.dto.ConsumptionAnalytics;
import com.bmsedge.analytics.dto.ConsumptionRequest;
import com.bmsedge.analytics.entity.ConsumptionRecord;
import com.bmsedge.analytics.repository.ConsumptionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private ConsumptionRecordRepository consumptionRecordRepository;

    public ResponseEntity<?> recordConsumption(ConsumptionRequest request) {
        // In a real implementation, you would:
        // 1. Fetch item details from inventory service
        // 2. Validate if sufficient quantity is available
        // 3. Update inventory quantity
        // 4. Record consumption

        // For demo purposes, creating a basic consumption record
        ConsumptionRecord record = new ConsumptionRecord(
                request.getItemId(),
                "Item Name", // This should come from inventory service
                request.getQuantityConsumed(),
                BigDecimal.ZERO, // This should be calculated after inventory update
                request.getConsumedBy(),
                request.getRemarks()
        );

        ConsumptionRecord savedRecord = consumptionRecordRepository.save(record);
        return ResponseEntity.ok(savedRecord);
    }

    public List<ConsumptionRecord> getConsumptionByItem(Long itemId) {
        return consumptionRecordRepository.findByItemId(itemId);
    }

    public List<ConsumptionRecord> getRecentConsumptions(int days) {
        LocalDateTime startDate = LocalDateTime.now().minusDays(days);
        return consumptionRecordRepository.findRecentConsumptions(startDate);
    }

    public List<ConsumptionRecord> getConsumptionByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return consumptionRecordRepository.findByConsumptionDateBetween(startDate, endDate);
    }

    public List<ConsumptionAnalytics> getConsumptionSummary() {
        List<Object[]> results = consumptionRecordRepository.findConsumptionSummary();
        List<ConsumptionAnalytics> analytics = new ArrayList<>();

        for (Object[] result : results) {
            ConsumptionAnalytics analytic = new ConsumptionAnalytics();
            analytic.setItemId((Long) result[0]);
            analytic.setItemName((String) result[1]);
            analytic.setTotalConsumed((BigDecimal) result[2]);
            analytic.setConsumptionCount(((Long) result[3]).intValue());
            analytic.setLastConsumption((LocalDateTime) result[4]);

            // Calculate averages
            LocalDateTime lastConsumption = analytic.getLastConsumption();
            LocalDateTime now = LocalDateTime.now();
            long daysBetween = ChronoUnit.DAYS.between(lastConsumption, now);

            if (daysBetween > 0) {
                analytic.setAverageDaily(analytic.getTotalConsumed().divide(
                        BigDecimal.valueOf(daysBetween), 2, RoundingMode.HALF_UP));
                analytic.setAverageWeekly(analytic.getAverageDaily().multiply(BigDecimal.valueOf(7)));
                analytic.setAverageMonthly(analytic.getAverageDaily().multiply(BigDecimal.valueOf(30)));
            }

            analytics.add(analytic);
        }

        return analytics;
    }

    public ConsumptionAnalytics getItemAnalytics(Long itemId) {
        List<ConsumptionRecord> records = consumptionRecordRepository.findByItemId(itemId);

        if (records.isEmpty()) {
            return null;
        }

        ConsumptionAnalytics analytics = new ConsumptionAnalytics();
        analytics.setItemId(itemId);
        analytics.setItemName(records.get(0).getItemName());

        BigDecimal totalConsumed = records.stream()
                .map(ConsumptionRecord::getQuantityConsumed)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        analytics.setTotalConsumed(totalConsumed);
        analytics.setConsumptionCount(records.size());

        // Find latest consumption
        LocalDateTime latestConsumption = records.stream()
                .map(ConsumptionRecord::getConsumptionDate)
                .max(LocalDateTime::compareTo)
                .orElse(null);

        analytics.setLastConsumption(latestConsumption);

        // Calculate averages
        if (latestConsumption != null) {
            LocalDateTime firstConsumption = records.stream()
                    .map(ConsumptionRecord::getConsumptionDate)
                    .min(LocalDateTime::compareTo)
                    .orElse(latestConsumption);

            long daysBetween = ChronoUnit.DAYS.between(firstConsumption, latestConsumption);

            if (daysBetween > 0) {
                analytics.setAverageDaily(totalConsumed.divide(
                        BigDecimal.valueOf(daysBetween), 2, RoundingMode.HALF_UP));
                analytics.setAverageWeekly(analytics.getAverageDaily().multiply(BigDecimal.valueOf(7)));
                analytics.setAverageMonthly(analytics.getAverageDaily().multiply(BigDecimal.valueOf(30)));
            }
        }

        return analytics;
    }
}