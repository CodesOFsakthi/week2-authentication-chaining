package com.capgemini.apitesting.week2.auth;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;

public class bearer {

	@Test
    public void bearerAuthTest() {

        RestAssured.given()
        .auth().oauth2("mySampleOAuthToken123")
//            .header("Authorization", "Bearer mySampleToken123")   // any token works(method - 2)
        .when()
            .get("https://httpbin.org/bearer")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(5000L))
            .header("Content-Type", containsString("application/json"))
            .body("authenticated", equalTo(true))
            .log().all();
    }


}