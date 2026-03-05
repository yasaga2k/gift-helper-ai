package com.cfg.gifthelper.core.repository;

import com.cfg.gifthelper.core.domain.GiftIdea;

import java.util.List;

public interface GiftIdeaRepository {

    List<GiftIdea> findByRequestId(Long requestId);

    void saveAll(List<GiftIdea> ideas);
}
