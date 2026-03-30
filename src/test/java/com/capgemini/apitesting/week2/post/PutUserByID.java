package com.capgemini.apitesting.week2.post;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PutUserByID {

    @Test
    public void updateUser() {

        User user = new User(
                10,
                "UpdatedUser10",
                "UpdatedPassword10"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .pathParam("id", 10)
            .body(user)
        .when()
            .put("https://fakerestapi.azurewebsites.net/api/v1/Users/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}