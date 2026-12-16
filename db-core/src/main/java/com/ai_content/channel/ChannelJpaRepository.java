package com.ai_content.channel;

import com.ai_content.channel.domain.ChannelStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChannelJpaRepository extends JpaRepository<ChannelEntity, Long> {
    boolean existsByUserIdAndChannelUrl(Long userId, String channelUrl);

    boolean existsByUserIdAndChannelUrlAndIdNot(Long userId, String channelUrl, Long id);

    List<ChannelEntity> findAllByUserIdAndStatusNotOrderByCreatedAtDesc(Long userId, ChannelStatus status);

    Optional<ChannelEntity> findByIdAndUserIdAndStatusNot(Long id, Long userId, ChannelStatus status);
}
