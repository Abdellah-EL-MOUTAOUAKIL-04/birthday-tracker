package ma.abdellah_el_moutaouakil.resource;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;
import ma.abdellah_el_moutaouakil.dto.request.CreateFriendRequest;
import ma.abdellah_el_moutaouakil.security.SecurityContextHolder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class FriendResourceTest {

    @InjectMock
    SecurityContextHolder securityContextHolder;

    @Test
    @TestSecurity(user = "abdellah", roles = "User")
    void testAddFriend() {
        Mockito.when(securityContextHolder.getAuthenticatedUserId()).thenReturn(1L);
        CreateFriendRequest request = new CreateFriendRequest();
        request.firstName = "New";
        request.lastName = "Friend";
        request.birthDate = LocalDate.of(2000, 1, 1);

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when().post("/api/friends")
                .then()
                .statusCode(201)
                .body("firstName", is("New"))
                .body("lastName", is("Friend"));
    }

    @Test
    @TestSecurity(user = "abdellah", roles = "User")
    void testGetFriendsByUser() {
        Mockito.when(securityContextHolder.getAuthenticatedUserId()).thenReturn(1L);
        given()
                .when().get("/api/friends")
                .then()
                .statusCode(200)
                .body("$", hasSize(3))
                .body("[0].firstName", is("Jean"))
                .body("[1].firstName", is("Marie"))
                .body("[2].firstName", is("Pierre"));
    }

    @Test
    void testGetFriends_Unauthorized() {
        given()
                .when().get("/api/friends")
                .then()
                .statusCode(401);
    }
}
