package ma.abdellah_el_moutaouakil.exception;

import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import ma.abdellah_el_moutaouakil.dto.response.ErrorResponse;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<RuntimeException> {

    @Context
    UriInfo uriInfo;

    @Override
    public Response toResponse(RuntimeException exception) {
        if (exception instanceof UserAlreadyExistsException) {
            return handleUserAlreadyExistsException((UserAlreadyExistsException) exception);
        }

        if (exception instanceof UserNotFoundException) {
            return handleUserNotFoundException((UserNotFoundException) exception);
        }

        if (exception instanceof FriendNotFoundException) {
            return handleFriendNotFoundException((FriendNotFoundException) exception);
        }

        if (exception instanceof UnauthorizedAccessException) {
            return handleUnauthorizedAccessException((UnauthorizedAccessException) exception);
        }

        if (exception instanceof InvalidCredentialsException) {
            return handleInvalidCredentialsException((InvalidCredentialsException) exception);
        }

        return handleGenericException(exception);
    }

    private Response handleUserAlreadyExistsException(UserAlreadyExistsException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.CONFLICT.getStatusCode(),
                "Conflict",
                exception.getMessage(),
                uriInfo.getPath()
        );
        return Response.status(Response.Status.CONFLICT).entity(errorResponse).build();
    }

    private Response handleUserNotFoundException(UserNotFoundException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.NOT_FOUND.getStatusCode(),
                "Not Found",
                exception.getMessage(),
                uriInfo.getPath()
        );
        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
    }

    private Response handleFriendNotFoundException(FriendNotFoundException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.NOT_FOUND.getStatusCode(),
                "Not Found",
                exception.getMessage(),
                uriInfo.getPath()
        );
        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
    }

    private Response handleUnauthorizedAccessException(UnauthorizedAccessException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.FORBIDDEN.getStatusCode(),
                "Forbidden",
                exception.getMessage(),
                uriInfo.getPath()
        );
        return Response.status(Response.Status.FORBIDDEN).entity(errorResponse).build();
    }

    private Response handleInvalidCredentialsException(InvalidCredentialsException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.UNAUTHORIZED.getStatusCode(),
                "Unauthorized",
                exception.getMessage(),
                uriInfo.getPath()
        );
        return Response.status(Response.Status.UNAUTHORIZED).entity(errorResponse).build();
    }

    private Response handleGenericException(Exception exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(),
                "Internal Server Error",
                "An unexpected error occurred",
                uriInfo.getPath()
        );
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorResponse).build();
    }
}
