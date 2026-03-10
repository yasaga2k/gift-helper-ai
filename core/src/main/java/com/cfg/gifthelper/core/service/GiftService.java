package com.cfg.gifthelper.core.service;

import ai.AiService;
import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.core.domain.GiftRequest;
import com.cfg.gifthelper.core.repository.GiftIdeaRepository;
import com.cfg.gifthelper.core.repository.GiftRequestRepository;

import java.time.LocalDateTime;
import java.util.List;

public class GiftService {
    private final GiftRequestRepository requestRepository;
    private final GiftIdeaRepository ideaRepository;
    private final AiService aiService;

    public GiftService(GiftRequestRepository requestRepository, GiftIdeaRepository ideaRepository, AiService aiService) {
        this.requestRepository = requestRepository;
        this.ideaRepository = ideaRepository;
        this.aiService = aiService;
    }

    public List<GiftIdea> generateGiftIdeas(GiftRequest request) {

        request.setCreatedAt(LocalDateTime.now());

        GiftRequest savedRequest = requestRepository.save(request);

        List<GiftIdea> ideas = ideaRepository.findByRequestId(savedRequest.getId());

        if (ideas.isEmpty()) {
            ideas = aiService.generateIdeas(savedRequest);
            ideaRepository.saveAll(ideas);
        }

        return ideas;
    }
}
