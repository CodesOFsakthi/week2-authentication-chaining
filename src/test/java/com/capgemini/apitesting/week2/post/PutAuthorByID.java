package com.capgemini.apitesting.week2.post;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PutAuthorByID {

    @Test
    public void updateAuthor() {

        Author author = new Author(
                1,          // id
                20,         // idBook
                "UpdatedFirst",
                "UpdatedLast"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .pathParam("id", 1)
            .body(author)
        .when()
            .put("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}