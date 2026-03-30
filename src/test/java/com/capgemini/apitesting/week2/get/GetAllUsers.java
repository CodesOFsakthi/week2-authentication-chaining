package com.capgemini.apitesting.week2.get;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetAllUsers {

    @Test
    public void getUsers() {

        RestAssured.given()
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/Users")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .header("Content-Type", containsString("application/json"))
            .body(notNullValue()) 
            .log().all();
    }
}