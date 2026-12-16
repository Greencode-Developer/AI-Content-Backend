package com.ai_content.followed_channel.command;

public record UpdateFollowedChannelCommand(
        Long id,
        Long userId,
        String channelUrl,
        String displayName,
        boolean isActive
) {
}
