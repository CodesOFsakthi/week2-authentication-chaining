package com.capgemini.apitesting.week2.get;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetCoverPhotoByID {

    @Test
    public void getCoverPhoto() {

        RestAssured.given()
            .pathParam("id", 1)
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .header("Content-Type", containsString("application/json"))
            .body(notNullValue()) 
            .log().all();
    }
}