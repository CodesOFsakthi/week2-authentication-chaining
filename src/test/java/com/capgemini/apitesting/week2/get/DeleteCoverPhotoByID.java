package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeleteCoverPhotoByID {

    @Test
    public void deleteCoverPhoto() {

        RestAssured.given()
            .pathParam("id", 1)
        .when()
            .delete("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}