
package com.subscribely.subscribe.respository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.subscribely.subscribe.entity.Subscription;

/**
 * SubscribeRepository
 */
@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {

}