package com.cfg.gifthelper.database.mapper;

import com.cfg.gifthelper.core.domain.GiftRequest;
import com.cfg.gifthelper.database.entity.GiftRequestEntity;
import org.springframework.stereotype.Component;

@Component
public class GiftRequestMapper {

    public GiftRequestEntity toEntity(GiftRequest request) {
        if(request == null) {
            return null;
        }

        GiftRequestEntity entityRequest = new GiftRequestEntity();
        entityRequest.setId(request.getId());
        entityRequest.setRecipient(request.getRecipient());
        entityRequest.setOccasion(request.getOccasion());
        entityRequest.setBudget(request.getBudget());
        entityRequest.setNotes(request.getNotes());
        entityRequest.setCreatedAt(request.getCreatedAt());

        return entityRequest;
    }

    public GiftRequest toDomain(GiftRequestEntity entity) {

        if (entity == null) {
            return null;
        }

        GiftRequest domain = new GiftRequest(
                entity.getRecipient(),
                entity.getOccasion(),
                entity.getBudget(),
                entity.getNotes()
        );

        domain.setId(entity.getId());
        domain.setCreatedAt(entity.getCreatedAt());

        return domain;
    }
}
