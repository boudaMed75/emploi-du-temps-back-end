package com.lkns.care.rh.auditing;




import java.util.Optional;




import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.lkns.care.rh.models.Utilisateur;



public class ApplicationAuditAware implements AuditorAware<Object>  {

    @Override

    public Optional<Object> getCurrentAuditor() {
    Authentication authentication =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication();
    if (authentication == null ||
        !authentication.isAuthenticated() ||
            authentication instanceof AnonymousAuthenticationToken
    ) {
        return Optional.empty();
    }

    Utilisateur userPrincipal = (Utilisateur) authentication.getPrincipal();
    return Optional.ofNullable(userPrincipal.getId());
}
    
    
    
}
