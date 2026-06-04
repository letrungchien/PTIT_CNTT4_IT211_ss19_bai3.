package org.example.bai3.service;

import org.example.bai3.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class RefreshTokenCleanupService {

    @Autowired
    private RefreshTokenRepository repo;

    // chạy mỗi ngày
    // @Scheduled(cron = "0 0 0 * * ?")
    public void cleanExpiredTokens() {
        repo.deleteByExpiryDateBefore(Instant.now());
    }
}