package com.cemcelik.spring_security_and_jjwt.service;

import java.util.Date;
import java.util.List;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

  private final SecretKey signingKey;
  private final SecretKey refreshSigningKey;

  private final long jwtExpiration;
  private final long refreshExpiration;

  public JwtService(
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.refresh-secret}") String refreshSecret,
      @Value("${jwt.expiration}") long jwtExpiration,
      @Value("${jwt.refresh-expiration}") long refreshExpiration) {

    this.signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    this.refreshSigningKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(refreshSecret));

    this.jwtExpiration = jwtExpiration;
    this.refreshExpiration = refreshExpiration;
  }

  // Access Token üret
  public String generateToken(UserDetails userDetails) {
    List<String> roles = userDetails.getAuthorities()
        .stream()
        .map(GrantedAuthority::getAuthority)
        .toList();

    return Jwts.builder()
        .subject(userDetails.getUsername())
        .claim("roles", roles)
        .claim("token_type", "access")
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
        .signWith(signingKey)
        .compact();
  }

  // Refresh Token üret
  public String generateRefreshToken(UserDetails userDetails) {
    return Jwts.builder()
        .subject(userDetails.getUsername())
        .claim("token_type", "refresh")
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + refreshExpiration))
        .signWith(refreshSigningKey)
        .compact();
  }

  // Access Token içerisindeki claim'leri oku
  private Claims extractAllClaims(String token) {
    return Jwts.parser()
        .verifyWith(signingKey)
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }

  // Refresh Token içerisindeki claim'leri oku
  private Claims extractRefreshClaims(String token) {
    return Jwts.parser()
        .verifyWith(refreshSigningKey)
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }

  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    Claims claims = extractAllClaims(token);

    return claimsResolver.apply(claims);
  }

  public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public List<String> extractRoles(String token) {
    return extractClaim(token, claims -> {
      List<?> roles = claims.get("roles", List.class);

      return roles.stream()
          .map(Object::toString)
          .toList();
    });
  }

  public String extractRefreshUsername(String token) {
    return extractRefreshClaims(token).getSubject();
  }

  // Access Token doğru mu
  public boolean isTokenValid(String token, UserDetails userDetails) {
    Claims claims = extractAllClaims(token);

    String username = claims.getSubject();
    String tokenType = claims.get("token_type", String.class);

    return username.equals(userDetails.getUsername())
        && "access".equals(tokenType);
  }

  // Refresh Token doğru mu
  public boolean isRefreshTokenValid(String token, UserDetails userDetails) {
    Claims claims = extractRefreshClaims(token);

    String username = claims.getSubject();
    String tokenType = claims.get("token_type", String.class);

    return username.equals(userDetails.getUsername())
        && "refresh".equals(tokenType);
  }

  public long getRefreshExpiration() {
    return refreshExpiration;
  }

}
