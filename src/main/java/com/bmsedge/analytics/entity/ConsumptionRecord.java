package com.bmsedge.analytics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "consumption_records")
public class ConsumptionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long itemId;

    @NotNull
    private String itemName;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(precision = 10, scale = 2)
    private BigDecimal quantityConsumed;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(precision = 10, scale = 2)
    private BigDecimal remainingQuantity;

    @NotNull
    private String consumedBy;

    @Column(name = "consumption_date")
    private LocalDateTime consumptionDate = LocalDateTime.now();

    private String remarks;

    // Constructors
    public ConsumptionRecord() {}

    public ConsumptionRecord(Long itemId, String itemName, BigDecimal quantityConsumed,
                             BigDecimal remainingQuantity, String consumedBy, String remarks) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantityConsumed = quantityConsumed;
        this.remainingQuantity = remainingQuantity;
        this.consumedBy = consumedBy;
        this.remarks = remarks;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public BigDecimal getQuantityConsumed() { return quantityConsumed; }
    public void setQuantityConsumed(BigDecimal quantityConsumed) { this.quantityConsumed = quantityConsumed; }

    public BigDecimal getRemainingQuantity() { return remainingQuantity; }
    public void setRemainingQuantity(BigDecimal remainingQuantity) { this.remainingQuantity = remainingQuantity; }

    public String getConsumedBy() { return consumedBy; }
    public void setConsumedBy(String consumedBy) { this.consumedBy = consumedBy; }

    public LocalDateTime getConsumptionDate() { return consumptionDate; }
    public void setConsumptionDate(LocalDateTime consumptionDate) { this.consumptionDate = consumptionDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}