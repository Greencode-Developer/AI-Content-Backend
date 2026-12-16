package com.ai_content.followed_channel.domain;

import com.ai_content.channel.domain.ChannelPlatform;
import com.ai_content.channel.domain.ChannelStatus;

import java.time.LocalDateTime;

public record FollowedChannel(
        Long id,
        Long userId,
        ChannelPlatform platform,
        String channelUrl,
        String displayName,
        boolean isActive,
        LocalDateTime lastFetchedAt,
        ChannelStatus status,
        LocalDateTime createdAt
) {
}
