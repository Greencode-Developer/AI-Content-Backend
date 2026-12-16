package com.ai_content.channel.service;

import com.ai_content.channel.command.CreateChannelCommand;
import com.ai_content.channel.command.DeleteChannelCommand;
import com.ai_content.channel.command.UpdateChannelCommand;
import com.ai_content.channel.domain.Channel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ChannelService {

    private final ChannelRepository channelRepository;

    @Transactional
    public Channel createChannel(CreateChannelCommand command) {
        return channelRepository.createChannel(
                command.userId(),
                command.channelUrl(),
                command.displayName(),
                command.isActive()
        );
    }

    public List<Channel> getChannels(Long userId) {
        return channelRepository.getChannels(userId);
    }

    @Transactional
    public Channel updateChannel(UpdateChannelCommand command) {
        return channelRepository.updateChannel(
                command.id(),
                command.userId(),
                command.channelUrl(),
                command.displayName(),
                command.isActive()
        );
    }

    @Transactional
    public void deleteChannel(DeleteChannelCommand command) {
        channelRepository.deleteChannel(command.id(), command.userId());
    }
}
