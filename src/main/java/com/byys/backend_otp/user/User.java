package com.byys.backend_otp.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "app_user")
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Encrypted or hashed in DB via column-level encryption / pgcrypto; store normalized E.164
    @Column(name = "phone", nullable = false, unique = true, length = 32)
    private String phone;

    @Column(name = "referral_code", nullable = false, unique = true, length = 16)
    private String referralCode;

    @Column(name = "referred_by_code", length = 16)
    private String referredByCode;

    @Column(name = "full_name", length = 128)
    private String fullName;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
}


