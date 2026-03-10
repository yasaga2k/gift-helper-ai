package com.cfg.gifthelper.database.repository;

import com.cfg.gifthelper.database.entity.GiftRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaGiftRequestRepository extends JpaRepository<GiftRequestEntity, Long> {
}
