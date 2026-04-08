package com.longnh.demowebflux.infrastructure.persistence.jpa.config;

import com.longnh.demowebflux.domain.account.values.enums.AccountRole;
import com.longnh.demowebflux.domain.account.values.enums.AccountStatus;
import io.r2dbc.spi.ConnectionFactory;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;

@Configuration
@RequiredArgsConstructor
@EnableR2dbcAuditing
public class R2dbcConfiguration extends AbstractR2dbcConfiguration {

  private final ConnectionFactory connectionFactory;

  @Override
  public ConnectionFactory connectionFactory() {
    return connectionFactory;
  }

  @Override
  protected List<Object> getCustomConverters() {
    return List.of(
        new AccountRoleReadConverter(),
        new AccountRoleWriteConverter(),
        new AccountStatusReadConverter(),
        new AccountStatusWriteConverter());
  }
}

@ReadingConverter
class AccountRoleReadConverter implements Converter<Integer, AccountRole> {
  @Override
  public AccountRole convert(Integer source) {
    return AccountRole.values()[source];
  }
}

// Converter từ Enum sang String
@WritingConverter
class AccountRoleWriteConverter implements Converter<AccountRole, Integer> {
  @Override
  public Integer convert(AccountRole source) {
    return source.ordinal();
  }
}

@ReadingConverter
class AccountStatusReadConverter implements Converter<Integer, AccountStatus> {
  @Override
  public AccountStatus convert(Integer source) {
    return AccountStatus.values()[source];
  }
}

// Converter từ Enum sang String
@WritingConverter
class AccountStatusWriteConverter implements Converter<AccountStatus, Integer> {
  @Override
  public Integer convert(AccountStatus source) {
    return source.ordinal();
  }
}
