package com.ai_content.channel;

import com.ai_content.channel.domain.Channel;
import com.ai_content.channel.domain.ChannelStatus;
import com.ai_content.channel.service.ChannelRepository;
import com.ai_content.common.error.CustomException;
import com.ai_content.common.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ChannelCoreRepository implements ChannelRepository {

    private final ChannelJpaRepository channelJpaRepository;

    @Override
    public Channel createChannel(Long userId, String channelUrl, String displayName, boolean isActive) {
        if (channelJpaRepository.existsByUserIdAndChannelUrl(userId, channelUrl)) {
            throw new CustomException(ErrorCode.CHANNEL_URL_ALREADY_EXISTS);
        }

        return ChannelEntity.toDomain(channelJpaRepository.save(
                ChannelEntity.create(userId, channelUrl, displayName, isActive)
        ));
    }

    @Override
    public List<Channel> getChannels(Long userId) {
        return channelJpaRepository.findAllByUserIdAndStatusNotOrderByCreatedAtDesc(userId, ChannelStatus.DELETED)
                .stream()
                .map(ChannelEntity::toDomain)
                .toList();
    }

    @Override
    public Channel updateChannel(Long id, Long userId, String channelUrl, String displayName, boolean isActive) {
        ChannelEntity entity = channelJpaRepository.findByIdAndUserIdAndStatusNot(
                        id, userId, ChannelStatus.DELETED)
                .orElseThrow(() -> new CustomException(ErrorCode.CHANNEL_NOT_FOUND));

        if (channelJpaRepository.existsByUserIdAndChannelUrlAndIdNot(userId, channelUrl, id)) {
            throw new CustomException(ErrorCode.CHANNEL_URL_ALREADY_EXISTS);
        }

        entity.update(channelUrl, displayName, isActive);
        return ChannelEntity.toDomain(channelJpaRepository.saveAndFlush(entity));
    }

    @Override
    public void deleteChannel(Long id, Long userId) {
        ChannelEntity entity = channelJpaRepository.findByIdAndUserIdAndStatusNot(
                        id, userId, ChannelStatus.DELETED)
                .orElseThrow(() -> new CustomException(ErrorCode.CHANNEL_NOT_FOUND));
        entity.delete();
    }
}
