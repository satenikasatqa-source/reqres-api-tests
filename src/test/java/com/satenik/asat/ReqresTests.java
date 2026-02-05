package com.satenik.asat;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import specs.TestBaseAPI;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Tag("api")
public class ReqresTests extends TestBaseAPI {

    @Test
    @Tag("smoke")
    @Tag("users")
    @DisplayName("1 — список пользователей (page=2)")
    void getUsersPage2Test() {
        given()
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("page", is(2))
                .body("data.size()", greaterThan(0));
    }

    @Test
    @Tag("smoke")
    @Tag("users")
    @DisplayName("2 — получить одного пользователя")
    void getSingleUserTest() {
        given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .body("data.id", is(2));
    }

    @Test
    @Tag("smoke")
    @Tag("auth")
    @DisplayName("3 — успешный логин")
    void successfulLoginTest() {
        String body = """
                {
                  "email": "eve.holt@reqres.in",
                  "password": "cityslicka"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue());
    }

    @Test
    @Tag("negative")
    @Tag("auth")
    @DisplayName("4 — логин без пароля → ошибка")
    void loginMissingPasswordTest() {
        String body = """
                {
                  "email": "eve.holt@reqres.in"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/login")
                .then()
                .statusCode(400)
                .body("error", is("Missing password"));
    }

    @Test
    @Tag("regression")
    @Tag("users")
    @DisplayName("5 — создание пользователя")
    void createUserTest() {
        String body = """
                {
                  "name": "Saten",
                  "job": "qa"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", is("Saten"))
                .body("job", is("qa"));
    }
}
