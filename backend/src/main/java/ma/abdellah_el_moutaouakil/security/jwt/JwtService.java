package ma.abdellah_el_moutaouakil.security.jwt;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Arrays;
import java.util.HashSet;

@ApplicationScoped
public class JwtService {

    @ConfigProperty(name = "jwt.duration")
    Long duration;

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    public String generateToken(Long userId, String username, String email) {
        return Jwt.issuer(issuer)
                .upn(username)
                .subject(userId.toString())
                .claim("email", email)
                .groups(new HashSet<>(Arrays.asList("User")))
                .expiresIn(duration)
                .sign();
    }
}
