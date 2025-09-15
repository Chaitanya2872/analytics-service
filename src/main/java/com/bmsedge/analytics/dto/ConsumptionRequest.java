package com.bmsedge.analytics.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class ConsumptionRequest {
    @NotNull
    private Long itemId;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal quantityConsumed;

    @NotBlank
    private String consumedBy;

    private String remarks;

    // Getters and Setters
    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public BigDecimal getQuantityConsumed() { return quantityConsumed; }
    public void setQuantityConsumed(BigDecimal quantityConsumed) { this.quantityConsumed = quantityConsumed; }

    public String getConsumedBy() { return consumedBy; }
    public void setConsumedBy(String consumedBy) { this.consumedBy = consumedBy; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}