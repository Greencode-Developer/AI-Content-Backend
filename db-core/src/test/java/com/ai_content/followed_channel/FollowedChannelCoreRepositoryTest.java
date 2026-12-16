package com.ai_content.followed_channel;

import com.ai_content.channel.domain.ChannelStatus;
import com.ai_content.common.error.CustomException;
import com.ai_content.common.error.ErrorCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FollowedChannelCoreRepositoryTest {

    @Mock
    private FollowedChannelJpaRepository followedChannelJpaRepository;

    @InjectMocks
    private FollowedChannelCoreRepository followedChannelCoreRepository;

    @Test
    void recordFetchDoesNotExposeFollowedChannelOwnedByDifferentUser() {
        when(followedChannelJpaRepository.findByIdAndUserIdAndStatusNot(
                7L, 10L, ChannelStatus.DELETED
        )).thenReturn(Optional.empty());

        CustomException exception = assertThrows(
                CustomException.class,
                () -> followedChannelCoreRepository.recordFetchCompleted(7L, 10L)
        );

        assertThat(exception.getErrorCode()).isEqualTo(ErrorCode.FOLLOWED_CHANNEL_NOT_FOUND);
    }
}
