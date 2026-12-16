package com.ai_content.followed_channel;

import com.ai_content.channel.domain.ChannelPlatform;
import com.ai_content.channel.domain.ChannelStatus;
import com.ai_content.followed_channel.domain.FollowedChannel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "followed_channels")
@EntityListeners(AuditingEntityListener.class)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FollowedChannelEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @Column(name = "last_fetched_at")
    private LocalDateTime lastFetchedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ChannelStatus status;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    private FollowedChannelEntity(Long userId, String channelUrl, String displayName, boolean isActive) {
        this.userId = userId;
        this.platform = ChannelPlatform.FANPAGE;
        this.channelUrl = channelUrl;
        this.displayName = displayName;
        this.isActive = isActive;
        this.status = ChannelStatus.ACTIVE;
    }

    public static FollowedChannelEntity create(Long userId, String channelUrl, String displayName, boolean isActive) {
        return new FollowedChannelEntity(userId, channelUrl, displayName, isActive);
    }

    public void update(String channelUrl, String displayName, boolean isActive) {
        this.channelUrl = channelUrl;
        this.displayName = displayName;
        this.isActive = isActive;
    }

    public void delete() {
        this.status = ChannelStatus.DELETED;
        this.deletedAt = LocalDateTime.now();
    }

    public void recordFetchCompleted() {
        this.lastFetchedAt = LocalDateTime.now();
    }

    public static FollowedChannel toDomain(FollowedChannelEntity entity) {
        return new FollowedChannel(
                entity.getId(),
                entity.getUserId(),
                entity.getPlatform(),
                entity.getChannelUrl(),
                entity.getDisplayName(),
                entity.isActive(),
                entity.getLastFetchedAt(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
