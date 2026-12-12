package com.cemcelik.spring_security_and_jjwt.entity;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.cemcelik.spring_security_and_jjwt.enums.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "app_users")
@Setter 
@Getter 
@NoArgsConstructor 
@AllArgsConstructor 
public class User implements UserDetails {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private String username;

  private String password;

  @Enumerated(EnumType.STRING)
  private Role role = Role.ROLE_USER;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return List.of(
      new SimpleGrantedAuthority(role.name())
    );
  }

}
