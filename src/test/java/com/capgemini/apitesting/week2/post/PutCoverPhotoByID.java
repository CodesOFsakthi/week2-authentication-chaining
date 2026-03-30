package com.capgemini.apitesting.week2.post;


import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PutCoverPhotoByID {

    @Test
    public void updateCoverPhoto() {

        CoverPhoto coverPhoto = new CoverPhoto(
                1,   // id
                10,  // idBook
                "https://placeholdit.imgix.net/~text?txtsize=33&txt=Updated+Cover&w=250&h=350"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .pathParam("id", 1)
            .body(coverPhoto)
        .when()
            .put("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            
            .body(notNullValue()) 
            .log().all();
    }
}