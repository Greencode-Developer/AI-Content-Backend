package com.ai_content.channel.command;

public record UpdateChannelCommand(
        Long id,
        Long userId,
        String channelUrl,
        String displayName,
        boolean isActive
) {
}
