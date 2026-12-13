package com.cemcelik.spring_security_and_jjwt.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

  @NotBlank(message = "Kullanıcı adı boş bırakılamaz")
  private String username;

  @NotBlank(message = "Şifre boş bırakılamaz")
  @Size(min = 6, message = "Şifre en az 6 karakter olmalıdır")
  private String password;

}
