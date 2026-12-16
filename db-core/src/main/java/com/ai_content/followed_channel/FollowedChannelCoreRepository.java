package com.ai_content.followed_channel;

import com.ai_content.channel.domain.ChannelStatus;
import com.ai_content.common.error.CustomException;
import com.ai_content.common.error.ErrorCode;
import com.ai_content.followed_channel.domain.FollowedChannel;
import com.ai_content.followed_channel.service.FollowedChannelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class FollowedChannelCoreRepository implements FollowedChannelRepository {

    private final FollowedChannelJpaRepository followedChannelJpaRepository;

    @Override
    public FollowedChannel createFollowedChannel(
            Long userId, String channelUrl, String displayName, boolean isActive
    ) {
        if (followedChannelJpaRepository.existsByUserIdAndChannelUrl(userId, channelUrl)) {
            throw new CustomException(ErrorCode.FOLLOWED_CHANNEL_URL_ALREADY_EXISTS);
        }

        return FollowedChannelEntity.toDomain(followedChannelJpaRepository.save(
                FollowedChannelEntity.create(userId, channelUrl, displayName, isActive)
        ));
    }

    @Override
    public List<FollowedChannel> getFollowedChannels(Long userId) {
        return followedChannelJpaRepository
                .findAllByUserIdAndStatusNotOrderByCreatedAtDesc(userId, ChannelStatus.DELETED)
                .stream()
                .map(FollowedChannelEntity::toDomain)
                .toList();
    }

    @Override
    public FollowedChannel updateFollowedChannel(
            Long id, Long userId, String channelUrl, String displayName, boolean isActive
    ) {
        FollowedChannelEntity entity = followedChannelJpaRepository.findByIdAndUserIdAndStatusNot(
                        id, userId, ChannelStatus.DELETED)
                .orElseThrow(() -> new CustomException(ErrorCode.FOLLOWED_CHANNEL_NOT_FOUND));

        if (followedChannelJpaRepository.existsByUserIdAndChannelUrlAndIdNot(userId, channelUrl, id)) {
            throw new CustomException(ErrorCode.FOLLOWED_CHANNEL_URL_ALREADY_EXISTS);
        }

        entity.update(channelUrl, displayName, isActive);
        return FollowedChannelEntity.toDomain(entity);
    }

    @Override
    public void deleteFollowedChannel(Long id, Long userId) {
        FollowedChannelEntity entity = followedChannelJpaRepository.findByIdAndUserIdAndStatusNot(
                        id, userId, ChannelStatus.DELETED)
                .orElseThrow(() -> new CustomException(ErrorCode.FOLLOWED_CHANNEL_NOT_FOUND));
        entity.delete();
    }

    @Override
    public void recordFetchCompleted(Long id, Long userId) {
        FollowedChannelEntity entity = followedChannelJpaRepository.findByIdAndUserIdAndStatusNot(
                        id, userId, ChannelStatus.DELETED)
                .orElseThrow(() -> new CustomException(ErrorCode.FOLLOWED_CHANNEL_NOT_FOUND));
        entity.recordFetchCompleted();
    }
}
