package com.capgemini.apitesting.week2.responsevalidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteProject {

    @Test
    public void deleteProjectTest() {

        given()
            .pathParam("projectId", "NH_PROJ_046")

        .when()
            .delete("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()
            .assertThat()
            .statusCode(204)   // 204 No Content 
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L));
    }
}