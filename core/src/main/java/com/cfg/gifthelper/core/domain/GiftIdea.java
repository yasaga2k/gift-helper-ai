package com.cfg.gifthelper.core.domain;

public class GiftIdea {

    private Long id;
    private Long requestId;
    private String idea;

    public GiftIdea(Long id, Long requestId, String idea) {
        this.id = id;
        this.requestId = requestId;
        this.idea = idea;
    }

    public Long getId() {
        return id;
    }

    public Long getRequestId() {
        return requestId;
    }

    public String getIdea() {
        return idea;
    }
}
