package org.mushyn.soft_develo_by_testing.config;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class AuditionConfiguration
    @version 1.0.0
    @since 15.04.2026 - 20.33
*/

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@Configuration
public class AuditionConfiguration {

    @Bean
    public AuditorAware<String> auditorAware() {
        return new AuditorAwareImpl();
    }


}