package com.cfg.gifthelper.core.repository;

import com.cfg.gifthelper.core.domain.GiftRequest;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface GiftRequestRepository {
    GiftRequest save(GiftRequest request);

    Optional<GiftRequest> findById(Long id);

    Page<GiftRequest> findAll(Pageable pageable);
}
