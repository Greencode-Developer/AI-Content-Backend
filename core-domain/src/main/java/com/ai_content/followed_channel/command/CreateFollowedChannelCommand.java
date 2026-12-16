package com.ai_content.followed_channel.command;

public record CreateFollowedChannelCommand(
        Long userId,
        String channelUrl,
        String displayName,
        boolean isActive
) {
}
