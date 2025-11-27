package ma.abdellah_el_moutaouakil.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class UserResourceTest {

    @Test
    @TestSecurity(user = "abdellah", roles = "User")
    void testGetUserById() {
        given()
                .when().get("/api/users/1")
                .then()
                .statusCode(200)
                .body("username", is("abdellah"));
    }

    @Test
    @TestSecurity(user = "bob", roles = "User")
    void testGetUserByUsername() {
        given()
                .when().get("/api/users/username/abdellah")
                .then()
                .statusCode(200)
                .body("username", is("abdellah"));
    }

    @Test
    void testGetUserById_Unauthorized() {
        given()
                .when().get("/api/users/1")
                .then()
                .statusCode(401);
    }

    @Test
    void testCheckEmailExists() {
        given()
                .when().get("/api/users/exists/email/abdellah@example.com")
                .then()
                .statusCode(200)
                .body(is("true"));
    }

    @Test
    void testCheckUsernameExists() {
        given()
                .when().get("/api/users/exists/username/abdellah")
                .then()
                .statusCode(200)
                .body(is("true"));
    }

    @Test
    void testCheckUsernameDoesNotExist() {
        given()
                .when().get("/api/users/exists/username/nonexistentuser")
                .then()
                .statusCode(200)
                .body(is("false"));
    }
}
