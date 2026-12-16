package com.ai_content.channel;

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
class ChannelCoreRepositoryTest {

    @Mock
    private ChannelJpaRepository channelJpaRepository;

    @InjectMocks
    private ChannelCoreRepository channelCoreRepository;

    @Test
    void createRejectsDuplicateUrlForSameUser() {
        when(channelJpaRepository.existsByUserIdAndChannelUrl(10L, "https://facebook.com/shop"))
                .thenReturn(true);

        CustomException exception = assertThrows(
                CustomException.class,
                () -> channelCoreRepository.createChannel(
                        10L, "https://facebook.com/shop", "Shop", true)
        );

        assertThat(exception.getErrorCode()).isEqualTo(ErrorCode.CHANNEL_URL_ALREADY_EXISTS);
        verify(channelJpaRepository, never()).save(any());
    }

    @Test
    void updateDoesNotExposeChannelOwnedByDifferentUser() {
        when(channelJpaRepository.findByIdAndUserIdAndStatusNot(5L, 10L, ChannelStatus.DELETED))
                .thenReturn(Optional.empty());

        CustomException exception = assertThrows(
                CustomException.class,
                () -> channelCoreRepository.updateChannel(
                        5L, 10L, "https://facebook.com/shop", "Shop", true)
        );

        assertThat(exception.getErrorCode()).isEqualTo(ErrorCode.CHANNEL_NOT_FOUND);
        verify(channelJpaRepository, never()).saveAndFlush(any());
    }
}
