package services;

import endpoints.Routes;
import io.restassured.response.Response;
import models.request.TestData;

import static io.restassured.RestAssured.given;
import static base.BaseTest.getRequestSpec;

public class UserService {

    private static final int PROJECT_ID = 2569;

    public Response getUsers() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(Routes.getUsers())
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response createUser(TestData request) {
        return given()
                .spec(getRequestSpec())
                .body(request)
                .when()
                .post(Routes.createUser(PROJECT_ID))
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response deleteUser(String id) {
        return given()
                .spec(getRequestSpec())
                .when()
                .delete(Routes.deleteUser(id, PROJECT_ID))
                .then()
                .log().all()
                .extract()
                .response();
    }

    // 🔥 Helper method to extract ID
    public String extractId(Response response) {
        return response.jsonPath().getString("data.id");
    }

    // 🔥 PUT - Full Update
    public Response updateUser(String id, TestData request) {
        return given()
                .spec(getRequestSpec())
                .body(request)
                .when()
                .put(Routes.updateUser(id, PROJECT_ID))
                .then()
                .log().all()
                .extract()
                .response();
    }

    // 🔥 PATCH - Partial Update
    public Response patchUser(String id, TestData request) {
        return given()
                .spec(getRequestSpec())
                .body(request)
                .when()
                .patch(Routes.patchUser(id, PROJECT_ID))
                .then()
                .log().all()
                .extract()
                .response();
    }



}
