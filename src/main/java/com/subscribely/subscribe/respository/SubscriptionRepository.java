
package com.subscribely.subscribe.respository;

import java.util.concurrent.Flow.Subscription;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * SubscribeRepository
 */
@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {

}