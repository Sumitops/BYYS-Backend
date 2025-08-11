package com.byys.backend_otp.referral;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;

public interface ReferralEventRepository extends JpaRepository<ReferralEvent, Long> {

    Page<ReferralEvent> findByReferrerUserIdOrderByOccurredAtDesc(Long referrerUserId, Pageable pageable);

    @Query("select count(e) from ReferralEvent e where e.referrerUserId = :userId and e.eventType in (com.byys.backend_otp.referral.ReferralEventType.SIGNUP, com.byys.backend_otp.referral.ReferralEventType.VERIFIED) and e.occurredAt between :start and :end")
    long countConversionsBetween(Long userId, Instant start, Instant end);
}


