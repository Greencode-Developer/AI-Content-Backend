package com.ai_content.followed_channel.service;

import com.ai_content.followed_channel.command.CreateFollowedChannelCommand;
import com.ai_content.followed_channel.command.DeleteFollowedChannelCommand;
import com.ai_content.followed_channel.command.UpdateFollowedChannelCommand;
import com.ai_content.followed_channel.domain.FollowedChannel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class FollowedChannelService {

    private final FollowedChannelRepository followedChannelRepository;

    @Transactional
    public FollowedChannel createFollowedChannel(CreateFollowedChannelCommand command) {
        return followedChannelRepository.createFollowedChannel(
                command.userId(),
                command.channelUrl(),
                command.displayName(),
                command.isActive()
        );
    }

    public List<FollowedChannel> getFollowedChannels(Long userId) {
        return followedChannelRepository.getFollowedChannels(userId);
    }

    @Transactional
    public FollowedChannel updateFollowedChannel(UpdateFollowedChannelCommand command) {
        return followedChannelRepository.updateFollowedChannel(
                command.id(),
                command.userId(),
                command.channelUrl(),
                command.displayName(),
                command.isActive()
        );
    }

    @Transactional
    public void deleteFollowedChannel(DeleteFollowedChannelCommand command) {
        followedChannelRepository.deleteFollowedChannel(command.id(), command.userId());
    }

    @Transactional
    public void recordFetchCompleted(Long id, Long userId) {
        followedChannelRepository.recordFetchCompleted(id, userId);
    }
}
