package uz.pdp.EduSphere.config;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import uz.pdp.EduSphere.entity.User;

import java.util.Objects;
import java.util.Optional;

/**
 Created by: Mehrojbek
 DateTime: 17/06/25 21:13
 **/
@Configuration
public class JpaAuditConfig {

    @Bean
    public AuditorAware<Long> auditorProvider() {
        return new AuditorAwareImpl();
    }

    public static class AuditorAwareImpl implements AuditorAware<Long> {
        @Override
        public Optional<Long> getCurrentAuditor() {
            try {
                SecurityContext securityContext = SecurityContextHolder.getContext();
                Authentication authentication = securityContext.getAuthentication();
                if (Objects.isNull(authentication) || Objects.isNull(authentication.getPrincipal()))
                    return Optional.empty();

                if (!(authentication.getPrincipal() instanceof User user))
                    return Optional.empty();

                return Optional.of(user.getId());
            } catch (Exception e) {
                return Optional.empty();
            }
        }
    }

}
