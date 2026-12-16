package com.ai_content.channel.command;

public record CreateChannelCommand(
        Long userId,
        String channelUrl,
        String displayName,
        boolean isActive
) {
}
