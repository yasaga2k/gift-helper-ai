package com.cfg.gifthelper.core.repository;

import com.cfg.gifthelper.core.domain.GiftRequest;

import java.util.List;
import java.util.Optional;

public interface GiftRequestRepository {
    GiftRequest save(GiftRequest request);

    Optional<GiftRequest> findById(Long id);

    List<GiftRequest> findAll();
}
