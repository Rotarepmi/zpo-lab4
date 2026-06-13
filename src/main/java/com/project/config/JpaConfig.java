package com.project.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing // Aby włączyć mechanizm Spring Data JPA Auditing, który automatycznie wypełnia pola takie jak te
public class JpaConfig { // opatrzone adnotacjami @CreatedDate i @LastModifiedDate, należy użyć adnotacji @EnableJpaAuditing
}
