package com.ai_content.controller.followed_channel.request;

import com.ai_content.followed_channel.command.UpdateFollowedChannelCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record UpdateFollowedChannelRequest(
        @NotBlank(message = "Channel URL is required")
        @Size(max = 2048, message = "Channel URL must not exceed 2048 characters")
        @URL(protocol = "https", message = "Channel URL must be a valid HTTPS URL")
        String channelUrl,

        @NotBlank(message = "Display name is required")
        @Size(max = 255, message = "Display name must not exceed 255 characters")
        String displayName,

        @NotNull(message = "Active status is required")
        Boolean isActive
) {
    public UpdateFollowedChannelCommand toCommand(Long id, Long userId) {
        return new UpdateFollowedChannelCommand(id, userId, channelUrl, displayName, isActive);
    }
}
