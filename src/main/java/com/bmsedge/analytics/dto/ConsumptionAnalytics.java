package com.bmsedge.analytics.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ConsumptionAnalytics {
    private Long itemId;
    private String itemName;
    private BigDecimal totalConsumed;
    private BigDecimal averageDaily;
    private BigDecimal averageWeekly;
    private BigDecimal averageMonthly;
    private LocalDateTime lastConsumption;
    private int consumptionCount;

    // Constructors
    public ConsumptionAnalytics() {}

    // Getters and Setters
    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public BigDecimal getTotalConsumed() { return totalConsumed; }
    public void setTotalConsumed(BigDecimal totalConsumed) { this.totalConsumed = totalConsumed; }

    public BigDecimal getAverageDaily() { return averageDaily; }
    public void setAverageDaily(BigDecimal averageDaily) { this.averageDaily = averageDaily; }

    public BigDecimal getAverageWeekly() { return averageWeekly; }
    public void setAverageWeekly(BigDecimal averageWeekly) { this.averageWeekly = averageWeekly; }

    public BigDecimal getAverageMonthly() { return averageMonthly; }
    public void setAverageMonthly(BigDecimal averageMonthly) { this.averageMonthly = averageMonthly; }

    public LocalDateTime getLastConsumption() { return lastConsumption; }
    public void setLastConsumption(LocalDateTime lastConsumption) { this.lastConsumption = lastConsumption; }

    public int getConsumptionCount() { return consumptionCount; }
    public void setConsumptionCount(int consumptionCount) { this.consumptionCount = consumptionCount; }
}