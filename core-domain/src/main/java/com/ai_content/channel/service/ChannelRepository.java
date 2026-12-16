package com.ai_content.channel.service;

import com.ai_content.channel.domain.Channel;

import java.util.List;

public interface ChannelRepository {

    Channel createChannel(Long userId, String channelUrl, String displayName, boolean isActive);

    List<Channel> getChannels(Long userId);

    Channel updateChannel(Long id, Long userId, String channelUrl, String displayName, boolean isActive);

    void deleteChannel(Long id, Long userId);
}
