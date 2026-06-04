package org.example.bai3.service;

import org.example.bai3.entity.RefreshToken;
import org.example.bai3.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.time.Instant;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository repo;

    public RefreshToken createRefreshToken(Long userId, String deviceId) {

        RefreshToken token = new RefreshToken();

        token.setUserId(userId);

        // nếu client không gửi deviceId → tự tạo
        token.setDeviceId(
                deviceId != null ? deviceId : UUID.randomUUID().toString()
        );

        token.setToken(UUID.randomUUID().toString());

        token.setExpiryDate(Instant.now().plusSeconds(7 * 24 * 60 * 60)); // 7 ngày

        return repo.save(token);
    }

    // logout 1 thiết bị
    public void logout(String token, String deviceId) {
        RefreshToken rt = repo.findByToken(token);

        if (rt != null && rt.getDeviceId().equals(deviceId)) {
            repo.deleteByToken(token);
        }
    }

    // logout tất cả thiết bị
    public void logoutAllDevices(Long userId) {
        repo.deleteByUserId(userId);
    }

    // cleanup token hết hạn
    public void cleanupExpiredTokens() {
        repo.deleteByExpiryDateBefore(Instant.now());
    }
}
