package com.byys.backend_otp.referral;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "referral_event")
@Getter
@Setter
@NoArgsConstructor
public class ReferralEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "referrer_user_id", nullable = false)
    private Long referrerUserId;

    @Column(name = "referred_user_id")
    private Long referredUserId;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false, length = 32)
    private ReferralEventType eventType;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt = Instant.now();
}


