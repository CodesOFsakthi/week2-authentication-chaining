package com.capgemini.apitesting.week2.responsevalidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostProject {

    @Test
    public void createProjectTest() {

        String requestBody = "{\n" +
                "  \"createdBy\": \"sung jinwoo\",\n" +
                "  \"projectName\": \"Solo-Leveling\",\n" +
                "  \"status\": \"Created\",\n" +
                "  \"teamSize\": 0\n" +
                "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)

        .when()
            .post("http://49.249.28.218:8091/addProject")

        .then()
            .log().all()
            .assertThat()
            .statusCode(201)
            .statusLine(containsString("HTTP"))
            .contentType("application/json")
            .time(lessThan(5000L))

            //  FIELD-LEVEL ASSERTIONS
            .body("createdBy", equalTo("sung jinwoo"))
            .body("projectName", equalTo("Solo-Leveling"))
            .body("status", equalTo("Created"))

            //  NOT NULL CHECKS
            .body("projectId", notNullValue())
            .body("createdOn", notNullValue())

            //  STRING MATCHING
            .body("projectId", containsString("PROJ"));
    }
}