package com.capgemini.apitesting.week2.post;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostBook {

    @Test
    public void createBook() {

        Book book = new Book(
                0,
                "Sample Book Title",
                "This is a sample description",
                250,
                "Sample excerpt text",
                "2026-03-12T03:23:27.319Z"
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(book)
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Books")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .header("Content-Type", containsString("application/json"))
            .body(notNullValue()) 
            .log().all();
    }
}