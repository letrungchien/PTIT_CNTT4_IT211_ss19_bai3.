package org.example.bai3.repository;

import jakarta.transaction.Transactional;
import org.example.bai3.entity.RefreshToken;
import org.springframework.data.jpa.repository.*;
import java.util.List;
import java.time.Instant;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    RefreshToken findByToken(String token);

    void deleteByToken(String token);

    // ✅ logout all devices
    @Transactional
    void deleteByUserId(Long userId);

    // ✅ cleanup expired tokens
    @Transactional
    void deleteByExpiryDateBefore(Instant now);

    List<RefreshToken> findByUserId(Long userId);
}
