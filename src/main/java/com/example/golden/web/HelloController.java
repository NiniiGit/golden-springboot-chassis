package com.example.golden.web;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  @GetMapping("/hello")
  public Map<String, Object> hello() {
    return Map.of("message", "hello from golden springboot chassis");
  }
}
