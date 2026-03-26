package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void testListAllTodos() {
        given()
            .when().get("/todos")
            .then()
            .statusCode(200);
    }

    @Test
    void testCreateAndFindTodo() {
        String id =
            given()
                .contentType(ContentType.JSON)
                .body("{\"title\":\"Test\",\"description\":\"Desc\"}")
            .when().post("/todos")
            .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract().path("id");

        given()
            .when().get("/todos/" + id)
            .then()
            .statusCode(200);
    }

    @Test
    void testFindNonExistentTodo() {
        given()
            .when().get("/todos/00000000-0000-0000-0000-000000000000")
            .then()
            .statusCode(404);
    }
}
