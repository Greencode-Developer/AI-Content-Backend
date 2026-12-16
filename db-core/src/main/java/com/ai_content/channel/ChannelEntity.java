package com.ai_content.channel;

import com.ai_content.BaseEntity;
import com.ai_content.channel.domain.Channel;
import com.ai_content.channel.domain.ChannelPlatform;
import com.ai_content.channel.domain.ChannelStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "channels")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChannelEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ChannelPlatform platform;

    @Column(name = "channel_url", nullable = false, length = 2048)
    private String channelUrl;

    @Column(name = "display_name", nullable = false)
    private String displayName;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ChannelStatus status;

    private ChannelEntity(Long userId, String channelUrl, String displayName, boolean isActive) {
        this.userId = userId;
        this.platform = ChannelPlatform.FANPAGE;
        this.channelUrl = channelUrl;
        this.displayName = displayName;
        this.isActive = isActive;
        this.status = ChannelStatus.ACTIVE;
    }

    public static ChannelEntity create(Long userId, String channelUrl, String displayName, boolean isActive) {
        return new ChannelEntity(userId, channelUrl, displayName, isActive);
    }

    public void update(String channelUrl, String displayName, boolean isActive) {
        this.channelUrl = channelUrl;
        this.displayName = displayName;
        this.isActive = isActive;
    }

    public void delete() {
        this.status = ChannelStatus.DELETED;
        super.softDelete();
    }

    public static Channel toDomain(ChannelEntity entity) {
        return new Channel(
                entity.getId(),
                entity.getUserId(),
                entity.getPlatform(),
                entity.getChannelUrl(),
                entity.getDisplayName(),
                entity.isActive(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
