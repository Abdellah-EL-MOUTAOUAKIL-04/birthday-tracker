package ma.abdellah_el_moutaouakil.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.abdellah_el_moutaouakil.dto.request.LoginRequest;
import ma.abdellah_el_moutaouakil.dto.request.RegisterRequest;
import ma.abdellah_el_moutaouakil.dto.response.LoginResponse;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.mapper.UserMapper;
import ma.abdellah_el_moutaouakil.security.jwt.JwtService;
import ma.abdellah_el_moutaouakil.service.AuthService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.Optional;

@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Authentication", description = "Endpoints d'authentification et d'inscription")
public class AuthResource {

    @Inject
    AuthService authService;

    @Inject
    UserMapper userMapper;

    @Inject
    JwtService jwtService;

    @POST
    @Path("/register")
    @Operation(summary = "Créer un nouveau compte", description = "Permet de créer un nouveau compte utilisateur")
    @APIResponse(responseCode = "201", description = "Compte créé avec succès",
            content = @Content(schema = @Schema(implementation = LoginResponse.class)))
    @APIResponse(responseCode = "400", description = "Données invalides")
    @SecurityRequirement(name = "")
    public Response register(RegisterRequest request) {
        User newUser = new User(request.username, request.email, request.password);
        User user = authService.register(newUser);
        String token = jwtService.generateToken(user.id, user.username, user.email);
        LoginResponse response = new LoginResponse(token, userMapper.toResponse(user));
        return Response.status(Response.Status.CREATED).entity(response).build();
    }


    @POST
    @Path("/login")
    @Operation(summary = "Se connecter", description = "Authentification avec email/username et mot de passe")
    @APIResponse(responseCode = "200", description = "Connexion réussie",
            content = @Content(schema = @Schema(implementation = LoginResponse.class)))
    @APIResponse(responseCode = "401", description = "Identifiants invalides")
    @SecurityRequirement(name = "")
    public Response login(LoginRequest request) {
        Optional<User> userOpt = authService.authenticate(request.emailOrUsername, request.password);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            String token = jwtService.generateToken(user.id, user.username, user.email);
            LoginResponse response = new LoginResponse(token, userMapper.toResponse(user));
            return Response.ok(response).build();
        }

        return Response.status(Response.Status.UNAUTHORIZED).build();
    }
}
