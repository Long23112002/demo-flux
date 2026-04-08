package com.longnh.demowebflux.domain.libraries.config;

import java.util.Locale;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.i18n.FixedLocaleContextResolver;
import org.springframework.web.server.i18n.LocaleContextResolver;

@Configuration
public class LocaleConfig {

  @Bean
  public LocaleContextResolver localeContextResolver() {
    return new FixedLocaleContextResolver(new Locale("vi", "VN"));
  }
}
