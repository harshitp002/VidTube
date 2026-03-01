package com.youtube.services;

import com.youtube.dtos.SubscriptionResponse;

public interface SubscriptionService {

    SubscriptionResponse subscribe(Long subscribedToUserId);

    SubscriptionResponse unsubscribe(Long subscribedToUserId);

    Long subscriberCount();

    Long subscriberCount(Long userId);
}
