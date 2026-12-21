package br.com.pferreira.helpdesk.ticket.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/**
 * @author Pedro Ferreira
 */

@Configuration
public class ClockConfig {

  @Bean
  Clock clock(){return Clock.systemUTC();}
}
