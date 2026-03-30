package com.capgemini.apitesting.week2.auth;


import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.*;

public class GetHiddenBasicAuth {

    @Test
    public void hiddenBasicAuthTest() {

        RestAssured.given()
            .auth().preemptive().basic("myUser", "myPassword")
            .pathParam("user", "myUser")
            .pathParam("passwd", "myPassword")
        .when()
            .get("https://httpbin.org/hidden-basic-auth/{user}/{passwd}")
        .then()
            .statusCode(200)
            .assertThat()
            
            
            .header("Content-Type", containsString("application/json"))
            .body("authenticated", equalTo(true))
            .body("user", equalTo("myUser"))
            .log().all();
    }
}
