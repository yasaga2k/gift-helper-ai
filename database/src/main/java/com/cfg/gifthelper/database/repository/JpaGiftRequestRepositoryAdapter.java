package com.cfg.gifthelper.database.repository;

import com.cfg.gifthelper.core.domain.GiftRequest;
import com.cfg.gifthelper.core.repository.GiftRequestRepository;
import com.cfg.gifthelper.database.entity.GiftRequestEntity;
import com.cfg.gifthelper.database.mapper.GiftRequestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaGiftRequestRepositoryAdapter implements GiftRequestRepository {

    private final JpaGiftRequestRepository repository;
    private final GiftRequestMapper mapper;

    @Override
    public GiftRequest save(GiftRequest request) {

        GiftRequestEntity entity = mapper.toEntity(request);

        GiftRequestEntity saved = repository.save(entity);

        return mapper.toDomain(saved);
    }

    @Override
    public Optional<GiftRequest> findById(Long id) {

        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Page<GiftRequest> findAll(Pageable pageable) {

        return repository.findAll(pageable)
                .map(mapper::toDomain);
    }
}