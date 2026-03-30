package com.capgemini.apitesting.week2.post;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostAnActivity {

    @Test
    public void createActivity() {

        Activity activity = new Activity();
        activity.setId(0);
        activity.setTitle("string");
        activity.setDueDate("2026-03-12T02:53:35.741Z");
        activity.setCompleted(true);

        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(activity)
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
        .then()
            .statusCode(200)
            .log().all();
    }
}