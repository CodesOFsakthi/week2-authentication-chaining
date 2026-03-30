package com.capgemini.apitesting.week2.post;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostAuthor {

    @Test
    public void createAuthor() {

        Author author = new Author(0, 10,"Maomao","Jinshi");
                
        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(author)
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
        .then()
            .statusCode(200)
            .log().all();
    }
}