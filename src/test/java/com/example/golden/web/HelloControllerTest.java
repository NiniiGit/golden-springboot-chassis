package com.example.golden.web;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloControllerTest {

  @Autowired
  private TestRestTemplate restTemplate;

  @Test
  void helloReturnsMessage() {
    var body = restTemplate.getForObject("/hello", String.class);
    assertThat(body).contains("hello from golden springboot chassis");
  }
}
