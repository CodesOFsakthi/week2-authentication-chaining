package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeleteActivityByID {

    @Test
    public void deleteActivity() {

        RestAssured.given()
            .pathParam("id", 1)
        .when()
            .delete("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}