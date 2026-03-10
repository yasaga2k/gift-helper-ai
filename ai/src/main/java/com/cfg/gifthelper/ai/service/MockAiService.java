package com.cfg.gifthelper.ai.service;

import ai.AiService;
import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.core.domain.GiftRequest;

import java.util.List;

public class MockAiService implements AiService {

    @Override
    public List<GiftIdea> generateIdeas(GiftRequest request) {
        // Реализация позже
        return List.of();
    }
}
