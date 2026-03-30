package com.capgemini.apitesting.week2.post;


import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostCoverPhoto {

    @Test
    public void createCoverPhoto() {

        CoverPhoto coverPhoto = new CoverPhoto(
                0,
                1,
                "https://placeholdit.imgix.net/~text?txtsize=33&txt=Book 1&w=250&h=350"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(coverPhoto)
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .body(notNullValue()) 
            .log().all();
    }
}