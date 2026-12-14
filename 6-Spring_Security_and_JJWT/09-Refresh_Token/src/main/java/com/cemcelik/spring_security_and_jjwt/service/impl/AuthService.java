package com.cemcelik.spring_security_and_jjwt.service.impl;

import java.time.Instant;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cemcelik.spring_security_and_jjwt.dto.AuthResponse;
import com.cemcelik.spring_security_and_jjwt.dto.LoginRequest;
import com.cemcelik.spring_security_and_jjwt.dto.RefreshRequest;
import com.cemcelik.spring_security_and_jjwt.dto.RegisterRequest;
import com.cemcelik.spring_security_and_jjwt.entity.RefreshToken;
import com.cemcelik.spring_security_and_jjwt.entity.User;
import com.cemcelik.spring_security_and_jjwt.enums.Role;
import com.cemcelik.spring_security_and_jjwt.repository.RefreshTokenRepository;
import com.cemcelik.spring_security_and_jjwt.repository.UserRepository;
import com.cemcelik.spring_security_and_jjwt.service.JwtService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;
  private final RefreshTokenRepository refreshTokenRepository;

  private AuthResponse generateAuthResponse(User user) {
    String accessToken = jwtService.generateToken(user);
    String refreshToken = jwtService.generateRefreshToken(user);
    RefreshToken refreshTokenEntity = new RefreshToken();
    refreshTokenEntity.setToken(refreshToken);
    Instant now = Instant.now();
    refreshTokenEntity.setCreatedAt(now);
    refreshTokenEntity.setExpiresAt(now.plusMillis(jwtService.getRefreshExpiration()));
    refreshTokenEntity.setUser(user);
    refreshTokenRepository.save(refreshTokenEntity);
    return new AuthResponse(accessToken, refreshToken);
  }

  public AuthResponse register(RegisterRequest request) {
    // Kullanıcı adı daha önce alınmış mı?
    if (userRepository.findByUsername(request.getUsername()).isPresent()) {
      throw new IllegalArgumentException("Bu kullanıcı adı zaten kullanılıyor.");
    }
    // Yeni kullanıcı oluştur
    User user = new User();
    user.setUsername(request.getUsername());
    // Şifreyi hash'leyerek kaydet
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    // Kullanıcı rolünü ver
    user.setRole(Role.ROLE_USER);
    userRepository.save(user);
    // Kayıt sonrası JWT üret
    return generateAuthResponse(user);
  }

  public AuthResponse login(LoginRequest request) {
    // Kullanıcı adı ve şifreyi doğrula
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getUsername(),
            request.getPassword()));
    // Doğrulama başarılıysa kullanıcıyı bul
    User user = userRepository.findByUsername(request.getUsername())
        .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı."));
    // JWT üret
    return generateAuthResponse(user);
  }

  @Transactional
  public AuthResponse refresh(RefreshRequest request) {
    // Token veritabanında kayıtlı mı
    RefreshToken storedToken = refreshTokenRepository
        .findByToken(request.getRefreshToken())
        .orElseThrow(() -> new IllegalArgumentException("Refresh Token bulunamadı."));
    // Token'ın veritabanındaki süresi dolmuş mu
    if (!Instant.now().isBefore(storedToken.getExpiresAt())) {
      throw new IllegalArgumentException("Refresh Token süresi dolmuş.");
    }
    // Token'ın sahibi olan kullanıcıyı al
    User user = storedToken.getUser();
    // JWT doğrulaması yap
    if (!jwtService.isRefreshTokenValid(
        request.getRefreshToken(), user)) {
      throw new IllegalArgumentException("Geçersiz Refresh Token.");
    }
    // Yeni Access Token üret
    String newAccessToken = jwtService.generateToken(user);
    // Mevcut Refresh Token'ı koru
    return new AuthResponse(
        newAccessToken,
        request.getRefreshToken());
  }
}
