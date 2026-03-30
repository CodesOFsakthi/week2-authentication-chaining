package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetAllAuthors {

    @Test
    public void getAuthor() {

        RestAssured.given()
           
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/Authors")
        .then()
            .statusCode(200)
            .log().all();
    }
}