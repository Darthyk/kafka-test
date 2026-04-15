package org.darthyk.repository;

import org.darthyk.entity.OutboxEvent;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {
    @Query("SELECT oe FROM OutboxEvent oe WHERE status = 1")
    List<OutboxEvent> findAllByStatusCreated(Pageable pageable);
}
