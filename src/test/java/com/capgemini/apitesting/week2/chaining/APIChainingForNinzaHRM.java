package com.capgemini.apitesting.week2.chaining;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class APIChainingForNinzaHRM {
    public static String id;

    @Test
    public void createProject() {
        File json = new File(".\\src\\test\\java\\RequestChaining\\CreateProject_Data.json");

        Response res = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(json)
        .when()
                .post("http://49.249.28.218:8091/addProject");

        System.out.println("Response body: " + res.prettyPrint());

        // assign directly to the static variable
        id = res.jsonPath().getString("projectId");
        System.out.println("The project id is -----> " + id);
        
        Assert.assertEquals(res.statusCode(),201);
        Assert.assertTrue(res.getTime()<3000);
        
    }
}