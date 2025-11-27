package ma.abdellah_el_moutaouakil.security;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Default;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

@RequestScoped
public class SecurityContextHolder {

    @Inject
    SecurityContext securityContext;

    @Inject
    JsonWebToken jwt;

    public Long getAuthenticatedUserId() {
        return Long.parseLong(jwt.getSubject());
    }

    public String getUsername() {
        return securityContext.getUserPrincipal().getName();
    }

    public boolean isUserInRole(String role) {
        return securityContext.isUserInRole(role);
    }
}
