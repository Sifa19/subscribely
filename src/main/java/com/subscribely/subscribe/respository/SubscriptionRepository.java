
package com.subscribely.subscribe.respository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.subscribely.subscribe.entity.Subscription;

/**
 * SubscribeRepository
 */
@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {

    @Query("SELECT DISTINCT s FROM Subscription s " +
       "LEFT JOIN FETCH s.items i " +
       "LEFT JOIN FETCH i.product " +
       "WHERE s.user.id = :userId")
    List<Subscription> findByUserIdWithItemsAndProducts(@Param("userId") Long userId);

}