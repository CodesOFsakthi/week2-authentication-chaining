package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeleteBookByID {

    @Test
    public void deleteBook() {

        RestAssured.given()
            .pathParam("id", 1)
        .when()
            .delete("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}