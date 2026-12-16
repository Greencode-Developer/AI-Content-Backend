package com.ai_content.followed_channel;

import com.ai_content.channel.domain.ChannelStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowedChannelJpaRepository extends JpaRepository<FollowedChannelEntity, Long> {
    boolean existsByUserIdAndChannelUrl(Long userId, String channelUrl);

    boolean existsByUserIdAndChannelUrlAndIdNot(Long userId, String channelUrl, Long id);

    List<FollowedChannelEntity> findAllByUserIdAndStatusNotOrderByCreatedAtDesc(Long userId, ChannelStatus status);

    Optional<FollowedChannelEntity> findByIdAndUserIdAndStatusNot(Long id, Long userId, ChannelStatus status);
}
