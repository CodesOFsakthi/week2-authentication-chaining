package com.capgemini.apitesting.week2.post;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PutActivityById {

    @Test
    public void updateActivity() {

        Activity activity = new Activity();
        activity.setId(1);
        activity.setTitle("Updated Title");
        activity.setDueDate("2026-03-12T02:53:35.741Z");
        activity.setCompleted(false);

        RestAssured.given()
            .header("Content-Type", "application/json")
            .pathParam("id", 1)
            .body(activity)
        .when()
            .put("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}
