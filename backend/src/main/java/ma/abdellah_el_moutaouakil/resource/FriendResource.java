package ma.abdellah_el_moutaouakil.resource;

import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.abdellah_el_moutaouakil.dto.request.CreateFriendRequest;
import ma.abdellah_el_moutaouakil.dto.response.FriendResponse;
import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.mapper.FriendMapper;
import ma.abdellah_el_moutaouakil.security.SecurityContextHolder;
import ma.abdellah_el_moutaouakil.service.FriendService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/friends")
@Authenticated
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Friends", description = "Gestion des amis et anniversaires")
@SecurityRequirement(name = "jwt")
public class FriendResource {

    @Inject
    FriendService friendService;

    @Inject
    FriendMapper friendMapper;

    @Inject
    SecurityContextHolder securityContextHolder;

    @POST
    @Operation(summary = "Ajouter un ami", description = "Créer un nouvel ami avec sa date d'anniversaire")
    @APIResponse(responseCode = "201", description = "Ami créé avec succès",
            content = @Content(schema = @Schema(implementation = FriendResponse.class)))
    public Response addFriend(CreateFriendRequest request) {
        Long userId = securityContextHolder.getAuthenticatedUserId();
        User user = new User();
        user.id = userId;

        Friend newFriend = new Friend(request.firstName, request.lastName, request.birthDate, null);
        Friend friend = friendService.addFriend(user, newFriend);
        return Response.status(Response.Status.CREATED).entity(friendMapper.toResponse(friend)).build();
    }

    @GET
    @Operation(summary = "Liste des amis", description = "Récupérer tous les amis de l'utilisateur connecté")
    @APIResponse(responseCode = "200", description = "Liste récupérée avec succès")
    public Response getFriendsByUser() {
        Long userId = securityContextHolder.getAuthenticatedUserId();
        List<Friend> friends = friendService.getFriendsByUser(userId);
        return Response.ok(friendMapper.toResponseList(friends)).build();
    }

    @GET
    @Path("/upcoming-birthdays")
    @Operation(summary = "Prochains anniversaires", description = "Récupérer les prochains anniversaires triés par date")
    @APIResponse(responseCode = "200", description = "Liste récupérée avec succès")
    public Response getUpcomingBirthdays() {
        Long userId = securityContextHolder.getAuthenticatedUserId();
        List<Friend> friends = friendService.getUpcomingBirthdays(userId);
        return Response.ok(friendMapper.toResponseList(friends)).build();
    }

    @DELETE
    @Path("/{friendId}")
    @Operation(summary = "Supprimer un ami", description = "Supprimer un ami de la liste")
    @APIResponse(responseCode = "204", description = "Ami supprimé avec succès")
    @APIResponse(responseCode = "404", description = "Ami non trouvé")
    public Response deleteFriend(@PathParam("friendId") Long friendId) {
        Long userId = securityContextHolder.getAuthenticatedUserId();
        friendService.deleteFriend(friendId, userId);
        return Response.noContent().build();
    }
}
