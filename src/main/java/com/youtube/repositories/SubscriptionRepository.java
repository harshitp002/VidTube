package com.youtube.repositories;

import com.youtube.entities.Subscription;
import com.youtube.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    boolean existsBySubscriberAndSubscribedTo(User subscriber, User subscribedTo);

    Optional<Subscription> findBySubscriberAndSubscribedTo(User subscriber, User subscribedTo);

    @Query("SELECT COUNT(s) from Subscription s WHERE s.subscribedTo = :user")
    Long count(@Param("user") User user);
}
