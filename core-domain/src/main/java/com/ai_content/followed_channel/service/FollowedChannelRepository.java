package com.ai_content.followed_channel.service;

import com.ai_content.followed_channel.domain.FollowedChannel;

import java.util.List;

public interface FollowedChannelRepository {

    FollowedChannel createFollowedChannel(Long userId, String channelUrl, String displayName, boolean isActive);

    List<FollowedChannel> getFollowedChannels(Long userId);

    FollowedChannel updateFollowedChannel(Long id, Long userId, String channelUrl, String displayName, boolean isActive);

    void deleteFollowedChannel(Long id, Long userId);

    void recordFetchCompleted(Long id, Long userId);
}
