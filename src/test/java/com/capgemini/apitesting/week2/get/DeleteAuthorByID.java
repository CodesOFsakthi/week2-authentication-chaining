package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeleteAuthorByID {

    @Test
    public void deleteAuthor() {

        RestAssured.given()
            .pathParam("id", 1)
        .when()
            .delete("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}