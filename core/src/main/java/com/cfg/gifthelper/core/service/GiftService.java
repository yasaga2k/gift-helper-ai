package com.cfg.gifthelper.core.service;

import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.core.domain.GiftRequest;
import com.cfg.gifthelper.core.repository.GiftIdeaRepository;
import com.cfg.gifthelper.core.repository.GiftRequestRepository;

import java.util.List;

public class GiftService {
    private final GiftRequestRepository requestRepository;
    private final GiftIdeaRepository ideaRepository;

    public GiftService(GiftRequestRepository requestRepository, GiftIdeaRepository ideaRepository) {
        this.requestRepository = requestRepository;
        this.ideaRepository = ideaRepository;
    }

    List<GiftIdea> generateGiftIdeas(GiftRequest request) {
        GiftRequest savedRequest = requestRepository.save(request);

        List<GiftIdea> ideas = ideaRepository.findByRequestId(savedRequest.getId());

        return ideas;
    }
}
