package com.capgemini.apitesting.week2.post;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PutBookByID {

    @Test
    public void updateBook() {

        Book book = new Book(
                1,                                     
                "Updated Book Title",                   
                "Updated description text",             
                350,                                    
                "Updated excerpt content",              
                "2026-03-12T03:23:27.319Z"              
        );

        RestAssured.given()
            .header("Content-Type", "application/json")
            .pathParam("id", 1)
            .body(book)
        .when()
            .put("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")
        .then()
            .statusCode(200)
            .assertThat()
            .time(lessThan(3000L))                
            .header("Content-Type", containsString("application/json"))
            .body(notNullValue()) 
            .log().all();
    }
}