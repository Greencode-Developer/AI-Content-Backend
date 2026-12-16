package com.ai_content.channel.domain;

import java.time.LocalDateTime;

public record Channel(
        Long id,
        Long userId,
        ChannelPlatform platform,
        String channelUrl,
        String displayName,
        boolean isActive,
        ChannelStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
