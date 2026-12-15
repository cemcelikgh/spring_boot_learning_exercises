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
public class RefreshRequest {

  @NotBlank(message = "Refresh token boş bırakılamaz")
  private String refreshToken;

}
