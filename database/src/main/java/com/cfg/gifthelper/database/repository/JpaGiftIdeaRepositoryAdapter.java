package com.cfg.gifthelper.database.repository;

import com.cfg.gifthelper.core.domain.GiftIdea;
import com.cfg.gifthelper.core.repository.GiftIdeaRepository;
import com.cfg.gifthelper.database.entity.GiftIdeaEntity;
import com.cfg.gifthelper.database.mapper.GiftIdeaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaGiftIdeaRepositoryAdapter implements GiftIdeaRepository {

    private final JpaGiftIdeaRepository repository;
    private final GiftIdeaMapper mapper;

    @Override
    public List<GiftIdea> findByRequestId(Long requestId) {
        List<GiftIdeaEntity> entities =
                repository.findByRequest_Id(requestId);

        return entities.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void saveAll(List<GiftIdea> ideas) {
        List<GiftIdeaEntity> entities = ideas.stream()
                .map(mapper::toEntity)
                .toList();

        repository.saveAll(entities);
    }
}