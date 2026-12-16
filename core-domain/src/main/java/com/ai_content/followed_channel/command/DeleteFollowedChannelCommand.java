package com.ai_content.followed_channel.command;

public record DeleteFollowedChannelCommand(Long id, Long userId) {
    public static DeleteFollowedChannelCommand of(Long id, Long userId) {
        return new DeleteFollowedChannelCommand(id, userId);
    }
}
