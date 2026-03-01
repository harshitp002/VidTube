package com.youtube.services.impl;

import com.youtube.dtos.SubscriptionResponse;
import com.youtube.entities.Subscription;
import com.youtube.entities.User;
import com.youtube.repositories.SubscriptionRepository;
import com.youtube.repositories.UserRepository;
import com.youtube.services.SubscriptionService;
import com.youtube.utils.AuthUtils;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final AuthUtils authUtils;
    private final UserRepository userRepository;

    public SubscriptionServiceImpl(SubscriptionRepository subscriptionRepository, AuthUtils authUtils, UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.authUtils = authUtils;
        this.userRepository = userRepository;
    }

    @Override
    public SubscriptionResponse subscribe(Long subscribedToUserId) {
        User subscriber = authUtils.getCurrentAuthenticatedUser();

        // user should not subscribe to itself
        if (subscriber.getUserId().equals(subscribedToUserId)) {
            throw new RuntimeException("Cannot subscribe to yourself");
        }

        // subscribedToUserId exists
        User subscribedTo = userRepository.findById(subscribedToUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // check if a subscription already exists
        boolean existsSubscription = subscriptionRepository.existsBySubscriberAndSubscribedTo(subscriber, subscribedTo);

        if (existsSubscription) {
            throw new RuntimeException("Already subscribed");
        }

        Subscription subscription = Subscription.builder()
                .subscriber(subscriber)
                .subscribedTo(subscribedTo)
                .build();

        subscriptionRepository.save(subscription);

        return new SubscriptionResponse("Subscribed successfully");
    }

    @Override
    public SubscriptionResponse unsubscribe(Long subscribedToUserId) {
        User subscriber = authUtils.getCurrentAuthenticatedUser();

        // subscribedToUserId exists
        User subscribedTo = userRepository.findById(subscribedToUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // check whether subscription exists or not,
        // and if exists, then get that subscription
        Subscription subscription = subscriptionRepository.findBySubscriberAndSubscribedTo(subscriber, subscribedTo)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        subscriptionRepository.delete(subscription);

        return new SubscriptionResponse("Unsubscribed successfully");
    }

    @Override
    public Long subscriberCount() {
        User user = authUtils.getCurrentAuthenticatedUser();
        return subscriptionRepository.count(user);
    }

    @Override
    public Long subscriberCount(Long userId) {
        return 0L;
    }
}
