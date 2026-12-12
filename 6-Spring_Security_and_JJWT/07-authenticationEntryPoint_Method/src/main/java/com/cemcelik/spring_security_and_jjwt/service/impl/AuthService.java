package com.cemcelik.spring_security_and_jjwt.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cemcelik.spring_security_and_jjwt.dto.AuthResponse;
import com.cemcelik.spring_security_and_jjwt.dto.LoginRequest;
import com.cemcelik.spring_security_and_jjwt.dto.RegisterRequest;
import com.cemcelik.spring_security_and_jjwt.entity.User;
import com.cemcelik.spring_security_and_jjwt.enums.Role;
import com.cemcelik.spring_security_and_jjwt.repository.UserRepository;
import com.cemcelik.spring_security_and_jjwt.service.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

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
    String token = jwtService.generateToken(user);
    return new AuthResponse(token);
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
    String token = jwtService.generateToken(user);
    return new AuthResponse(token);
  }
}
