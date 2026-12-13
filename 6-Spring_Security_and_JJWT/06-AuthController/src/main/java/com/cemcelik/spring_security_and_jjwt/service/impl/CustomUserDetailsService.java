package com.cemcelik.spring_security_and_jjwt.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cemcelik.spring_security_and_jjwt.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {
    return userRepository.findByUsername(username)
      .orElseThrow(() ->
        new UsernameNotFoundException(
          "Kullanıcı bulunamadı: " + username
        )
      );
  }

}
