package org.example.bai3.controller;

import org.example.bai3.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private RefreshTokenService refreshTokenService;

    // logout 1 thiết bị
    @PostMapping("/logout")
    public String logout(
            @RequestParam String token,
            @RequestParam String deviceId
    ) {
        refreshTokenService.logout(token, deviceId);
        return "Logged out current device";
    }

    // logout tất cả thiết bị
    @PostMapping("/logoutAllDevices")
    public String logoutAll(@RequestParam Long userId) {
        refreshTokenService.logoutAllDevices(userId);
        return "Logged out all devices";
    }
}
