package com.cemcelik.spring_security_and_jjwt.filter;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cemcelik.spring_security_and_jjwt.service.JwtService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  private final JwtService jwtService;
  private final UserDetailsService userDetailsService;

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {
    final String authHeader = request.getHeader("Authorization");
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      filterChain.doFilter(request, response);
      return;
    }
    final String jwt = authHeader.substring(7);
    try {
      String username = jwtService.extractUsername(jwt);
      if (username == null) {
        response.sendError(
            HttpServletResponse.SC_UNAUTHORIZED,
            "Geçersiz JWT.");
        return;
      }
      if (SecurityContextHolder.getContext().getAuthentication() == null) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        if (!jwtService.isTokenValid(jwt, userDetails)) {
          response.sendError(
              HttpServletResponse.SC_UNAUTHORIZED,
              "Geçersiz veya süresi dolmuş JWT.");
          return;
        }
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
            userDetails,
            null,
            userDetails.getAuthorities());
            System.out.println("Username: " + authentication.getName());
System.out.println("Authenticated: " + authentication.isAuthenticated());
System.out.println("Authorities: " + authentication.getAuthorities());
        authentication.setDetails(
            new WebAuthenticationDetailsSource()
                .buildDetails(request));
        SecurityContextHolder.getContext()
            .setAuthentication(authentication);
      }
    } catch (JwtException | IllegalArgumentException | UsernameNotFoundException e) {
      response.sendError(
          HttpServletResponse.SC_UNAUTHORIZED,
          "Geçersiz veya süresi dolmuş JWT.");
      return;
    }
    filterChain.doFilter(request, response);
  }
}
