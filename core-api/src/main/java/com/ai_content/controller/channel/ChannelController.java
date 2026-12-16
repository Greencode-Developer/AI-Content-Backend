package com.ai_content.controller.channel;

import com.ai_content.channel.command.DeleteChannelCommand;
import com.ai_content.channel.domain.Channel;
import com.ai_content.channel.service.ChannelService;
import com.ai_content.config.web.annotation.CurrentUser;
import com.ai_content.controller.channel.request.CreateChannelRequest;
import com.ai_content.controller.channel.request.UpdateChannelRequest;
import com.ai_content.user.domain.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/channels")
@RequiredArgsConstructor
public class ChannelController {

    private final ChannelService channelService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Channel createChannel(
            @CurrentUser User user,
            @RequestBody @Valid CreateChannelRequest request
    ) {
        return channelService.createChannel(request.toCommand(user.id()));
    }

    @GetMapping
    public List<Channel> getChannels(@CurrentUser User user) {
        return channelService.getChannels(user.id());
    }

    @PutMapping("/{id}")
    public Channel updateChannel(
            @CurrentUser User user,
            @PathVariable Long id,
            @RequestBody @Valid UpdateChannelRequest request
    ) {
        return channelService.updateChannel(request.toCommand(id, user.id()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteChannel(@CurrentUser User user, @PathVariable Long id) {
        channelService.deleteChannel(DeleteChannelCommand.of(id, user.id()));
    }
}
