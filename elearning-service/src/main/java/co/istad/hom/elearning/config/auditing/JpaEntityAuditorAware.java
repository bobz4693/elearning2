package co.istad.hom.elearning.config.auditing;

import co.istad.hom.elearning.security.AuthUtils;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaEntityAuditorAware implements AuditorAware<String> {

    @NullMarked
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.ofNullable(AuthUtils.extractUserId());
    }

}
