package com.capgemini.apitesting.week2.post;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostUser {

    @Test
    public void createUser() {

        User user = new User(
                10,
                "User 10",
                "Password10"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(user)
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Users")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .header("Content-Type", containsString("application/json"))
            .body(notNullValue()) 
            .log().all();
    }
}