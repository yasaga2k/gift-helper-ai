package com.cfg.gifthelper.core.domain;

import java.time.LocalDateTime;

public class GiftRequest {

    private Long id;
    private String recipient;
    private String occasion;
    private Integer budget;
    private LocalDateTime createdAt;
    private String notes;

    public GiftRequest(String recipient, String occasion, Integer budget, String notes) {
        this.occasion = occasion;
        this.recipient = recipient;
        this.budget = budget;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getOccasion() {
        return occasion;
    }

    public Integer getBudget() {
        return budget;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getNotes() {
        return notes;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
