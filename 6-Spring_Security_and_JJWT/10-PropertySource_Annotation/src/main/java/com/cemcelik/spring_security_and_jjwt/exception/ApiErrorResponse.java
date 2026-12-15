package com.cemcelik.spring_security_and_jjwt.exception;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiErrorResponse {

  private int status;
  private String message;
  private Instant timestamp;
  private String path;

}
