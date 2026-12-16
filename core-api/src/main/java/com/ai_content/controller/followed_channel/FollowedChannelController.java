package com.ai_content.controller.followed_channel;

import com.ai_content.config.web.annotation.CurrentUser;
import com.ai_content.controller.followed_channel.request.CreateFollowedChannelRequest;
import com.ai_content.controller.followed_channel.request.UpdateFollowedChannelRequest;
import com.ai_content.followed_channel.command.DeleteFollowedChannelCommand;
import com.ai_content.followed_channel.domain.FollowedChannel;
import com.ai_content.followed_channel.service.FollowedChannelService;
import com.ai_content.user.domain.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/followed-channels")
@RequiredArgsConstructor
public class FollowedChannelController {

    private final FollowedChannelService followedChannelService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FollowedChannel createFollowedChannel(
            @CurrentUser User user,
            @RequestBody @Valid CreateFollowedChannelRequest request
    ) {
        return followedChannelService.createFollowedChannel(request.toCommand(user.id()));
    }

    @GetMapping
    public List<FollowedChannel> getFollowedChannels(@CurrentUser User user) {
        return followedChannelService.getFollowedChannels(user.id());
    }

    @PutMapping("/{id}")
    public FollowedChannel updateFollowedChannel(
            @CurrentUser User user,
            @PathVariable Long id,
            @RequestBody @Valid UpdateFollowedChannelRequest request
    ) {
        return followedChannelService.updateFollowedChannel(request.toCommand(id, user.id()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFollowedChannel(@CurrentUser User user, @PathVariable Long id) {
        followedChannelService.deleteFollowedChannel(DeleteFollowedChannelCommand.of(id, user.id()));
    }
}
