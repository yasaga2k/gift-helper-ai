package com.cfg.gifthelper.database.mapper;

import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.database.entity.GiftIdeaEntity;
import com.cfg.gifthelper.database.entity.GiftRequestEntity;
import org.springframework.stereotype.Component;

@Component
public class GiftIdeaMapper {

    public GiftIdeaEntity toEntity(GiftIdea idea) {
        if (idea == null) {
            return null;
        }

        GiftIdeaEntity entityIdea = new GiftIdeaEntity();
        entityIdea.setId(idea.getId());
        entityIdea.setIdea(idea.getIdea());

        GiftRequestEntity request = new GiftRequestEntity();
        request.setId(idea.getRequestId());

        entityIdea.setRequest(request);

        return entityIdea;
    }

    public GiftIdea toDomain(GiftIdeaEntity entity) {
        if (entity == null) {
            return null;
        }

        GiftIdea ideaDomain = new GiftIdea(
                entity.getId(),
                entity.getRequest().getId(),
                entity.getIdea()
        );
        return ideaDomain;
    }
}
