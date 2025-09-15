package com.bmsedge.analytics.repository;

import com.bmsedge.analytics.entity.ConsumptionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsumptionRecordRepository extends JpaRepository<ConsumptionRecord, Long> {
    List<ConsumptionRecord> findByItemId(Long itemId);

    List<ConsumptionRecord> findByItemIdAndConsumptionDateBetween(
            Long itemId, LocalDateTime startDate, LocalDateTime endDate);

    List<ConsumptionRecord> findByConsumptionDateBetween(
            LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT c FROM ConsumptionRecord c WHERE c.consumptionDate >= :date")
    List<ConsumptionRecord> findRecentConsumptions(@Param("date") LocalDateTime date);

    @Query("SELECT c.itemId, c.itemName, SUM(c.quantityConsumed) as totalConsumed, " +
            "COUNT(c) as consumptionCount, MAX(c.consumptionDate) as lastConsumption " +
            "FROM ConsumptionRecord c GROUP BY c.itemId, c.itemName")
    List<Object[]> findConsumptionSummary();
}