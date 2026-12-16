package com.ai_content.channel.command;

public record DeleteChannelCommand(Long id, Long userId) {
    public static DeleteChannelCommand of(Long id, Long userId) {
        return new DeleteChannelCommand(id, userId);
    }
}
