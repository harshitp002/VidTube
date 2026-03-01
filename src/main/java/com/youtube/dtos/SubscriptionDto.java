package com.youtube.dtos;

import java.time.Instant;

public record SubscriptionDto(
        Long subId,
        UserDto subscriber,
        UserDto subscriberTo,
        Instant createdAt,
        Instant updatedAt
) {
}
