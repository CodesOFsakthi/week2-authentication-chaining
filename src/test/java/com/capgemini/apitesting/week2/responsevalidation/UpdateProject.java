package com.capgemini.apitesting.week2.responsevalidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateProject {

    @Test
    public void updateProjectTest() {

        String requestBody = "{\n" +
                "  \"createdBy\": \"maomao\",\n" +
                "  \"projectName\": \"dashboard_updated_046\",\n" +   // MUST be unique
                "  \"status\": \"In Progress\"\n" +
                "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .pathParam("projectId", "NH_PROJ_046")

        .when()
            .put("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()
            .assertThat()
            .statusCode(200)
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L));
    }
}