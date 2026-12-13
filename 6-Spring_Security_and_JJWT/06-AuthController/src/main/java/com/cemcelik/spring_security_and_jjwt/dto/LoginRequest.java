package com.cemcelik.spring_security_and_jjwt.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

  @NotBlank(message = "Kullanıcı adı boş bırakılamaz")
  private String username;

  @NotBlank(message = "Şifre boş bırakılamaz")
  private String password;

}
