package com.byys.backend_otp.referral;

import com.byys.backend_otp.user.User;
import com.byys.backend_otp.user.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Map;

@RestController
@RequestMapping("/referrals")
@Validated
public class ReferralController {

    private final UserRepository userRepository;
    private final ReferralEventRepository referralEventRepository;

    public ReferralController(UserRepository userRepository, ReferralEventRepository referralEventRepository) {
        this.userRepository = userRepository;
        this.referralEventRepository = referralEventRepository;
    }

    @GetMapping("/share-link")
    public ResponseEntity<?> shareLink(@AuthenticationPrincipal UserDetails principal, @RequestParam(defaultValue = "https://app.example.com/ref") String base) {
        User user = userRepository.findByPhone(principal.getUsername()).orElseThrow();
        String link = base + "?code=" + user.getReferralCode();
        return ResponseEntity.ok(Map.of("link", link));
    }

    @PostMapping("/track/share")
    public ResponseEntity<?> trackShare(@AuthenticationPrincipal UserDetails principal) {
        User user = userRepository.findByPhone(principal.getUsername()).orElseThrow();
        ReferralEvent event = new ReferralEvent();
        event.setReferrerUserId(user.getId());
        event.setEventType(ReferralEventType.SHARE);
        referralEventRepository.save(event);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/history")
    public Page<ReferralEvent> history(@AuthenticationPrincipal UserDetails principal,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "20") int size) {
        User user = userRepository.findByPhone(principal.getUsername()).orElseThrow();
        Pageable pageable = PageRequest.of(page, size);
        return referralEventRepository.findByReferrerUserIdOrderByOccurredAtDesc(user.getId(), pageable);
    }

    @GetMapping("/leaderboard/daily")
    public ResponseEntity<?> dailyLeaderboard(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "100") int size) {
        // Placeholder stub: in production use materialized views or aggregated table
        return ResponseEntity.ok(Map.of("message", "Daily leaderboard endpoint to be implemented with aggregation"));
    }

    @GetMapping("/leaderboard/weekly")
    public ResponseEntity<?> weeklyLeaderboard(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "100") int size) {
        return ResponseEntity.ok(Map.of("message", "Weekly leaderboard endpoint to be implemented with aggregation and reset"));
    }
}


