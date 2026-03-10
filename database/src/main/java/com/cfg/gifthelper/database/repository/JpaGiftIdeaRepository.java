package com.cfg.gifthelper.database.repository;

import com.cfg.gifthelper.database.entity.GiftIdeaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaGiftIdeaRepository extends JpaRepository<GiftIdeaEntity, Long> {
    List<GiftIdeaEntity> findByRequest_Id(Long requestId);
}
