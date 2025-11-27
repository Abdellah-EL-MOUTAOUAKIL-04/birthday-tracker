package ma.abdellah_el_moutaouakil.resource;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import ma.abdellah_el_moutaouakil.dto.request.LoginRequest;
import ma.abdellah_el_moutaouakil.dto.request.RegisterRequest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
class AuthResourceTest {

    @Test
    void testRegisterAndLogin() {
        // Test Registration
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.username = "newuser";
        registerRequest.email = "newuser@example.com";
        registerRequest.password = "password123";

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(registerRequest)
                .when().post("/api/auth/register")
                .then()
                .statusCode(201)
                .body("token", notNullValue())
                .body("user.username", is("newuser"));

        // Test Login
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.emailOrUsername = "newuser@example.com";
        loginRequest.password = "password123";

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(loginRequest)
                .when().post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .body("user.username", is("newuser"));
    }

    @Test
    void testLogin_Unauthorized() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.emailOrUsername = "nonexistentuser";
        loginRequest.password = "wrongpassword";

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(loginRequest)
                .when().post("/api/auth/login")
                .then()
                .statusCode(401);
    }
}
