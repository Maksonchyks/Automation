package org.mushyn.soft_develo_by_testing.config;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class AuditorAwareImpl
    @version 1.0.0
    @since 15.04.2026 - 20.33
*/

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        //return Optional.of("admin");
        return Optional.of(System.getProperty("user.name"));
    }
}