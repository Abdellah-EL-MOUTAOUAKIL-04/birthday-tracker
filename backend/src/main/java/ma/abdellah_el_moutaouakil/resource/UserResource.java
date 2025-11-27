package ma.abdellah_el_moutaouakil.resource;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.abdellah_el_moutaouakil.dto.response.UserResponse;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.UserNotFoundException;
import ma.abdellah_el_moutaouakil.mapper.UserMapper;
import ma.abdellah_el_moutaouakil.service.UserService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Users", description = "Gestion des utilisateurs")
public class UserResource {

    @Inject
    UserService userService;

    @Inject
    UserMapper userMapper;

    @GET
    @Path("/{userId}")
    @RolesAllowed("User")
    @Operation(summary = "Récupérer un utilisateur par ID", description = "Récupère les informations d'un utilisateur spécifique")
    @APIResponse(responseCode = "200", description = "Utilisateur trouvé",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @APIResponse(responseCode = "404", description = "Utilisateur non trouvé")
    @SecurityRequirement(name = "jwt")
    public Response getUserById(@Parameter(description = "ID de l'utilisateur") @PathParam("userId") Long userId) {
        User user = userService.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return Response.ok(userMapper.toResponse(user)).build();
    }

    @GET
    @Path("/username/{username}")
    @RolesAllowed("User")
    @Operation(summary = "Récupérer un utilisateur par username", description = "Récupère les informations d'un utilisateur par son nom d'utilisateur")
    @APIResponse(responseCode = "200", description = "Utilisateur trouvé",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @APIResponse(responseCode = "404", description = "Utilisateur non trouvé")
    @SecurityRequirement(name = "jwt")
    public Response getUserByUsername(@Parameter(description = "Nom d'utilisateur") @PathParam("username") String username) {
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        return Response.ok(userMapper.toResponse(user)).build();
    }

    @GET
    @Path("/exists/email/{email}")
    @PermitAll
    @Operation(summary = "Vérifier si un email existe", description = "Vérifie si un email est déjà utilisé (pour validation frontend)")
    @APIResponse(responseCode = "200", description = "Résultat de la vérification",
            content = @Content(schema = @Schema(implementation = Boolean.class)))
    @SecurityRequirement(name = "")
    public Response checkEmailExists(@Parameter(description = "Email à vérifier") @PathParam("email") String email) {
        return Response.ok(userService.existsByEmail(email)).build();
    }

    @GET
    @Path("/exists/username/{username}")
    @PermitAll
    @Operation(summary = "Vérifier si un username existe", description = "Vérifie si un nom d'utilisateur est déjà pris (pour validation frontend)")
    @APIResponse(responseCode = "200", description = "Résultat de la vérification",
            content = @Content(schema = @Schema(implementation = Boolean.class)))
    @SecurityRequirement(name = "")
    public Response checkUsernameExists(@Parameter(description = "Username à vérifier") @PathParam("username") String username) {
        return Response.ok(userService.existsByUsername(username)).build();
    }
}
