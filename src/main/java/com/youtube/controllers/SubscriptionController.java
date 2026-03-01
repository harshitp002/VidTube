package com.youtube.controllers;

import com.youtube.dtos.SubscriptionResponse;
import com.youtube.services.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/subscribe/{subscribedToUserId}")
    public ResponseEntity<SubscriptionResponse> subscribeChannel(@PathVariable Long subscribedToUserId) {
        return ResponseEntity.ok(subscriptionService.subscribe(subscribedToUserId));
    }

    @PostMapping("/unsubscribe/{subscribedToUserId}")
    public ResponseEntity<SubscriptionResponse> unsubscribeChannel(@PathVariable Long subscribedToUserId) {
        return ResponseEntity.ok(subscriptionService.unsubscribe(subscribedToUserId));
    }

    @GetMapping("/subscriber-count")
    public ResponseEntity<SubscriptionResponse> subscriberCount() {
        return ResponseEntity.ok(new SubscriptionResponse(String.valueOf(subscriptionService.subscriberCount())));
    }
}
