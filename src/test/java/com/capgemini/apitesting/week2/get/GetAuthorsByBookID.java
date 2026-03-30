package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetAuthorsByBookID {

    @Test
    public void getAuthorsByBook() {

        RestAssured.given()
            .pathParam("idBook", 10)
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/Authors/authors/books/{idBook}")
        .then()
            .statusCode(200)
            .log().all();
    }
}