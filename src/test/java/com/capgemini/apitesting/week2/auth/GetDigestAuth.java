package com.capgemini.apitesting.week2.auth;

import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class GetDigestAuth {

    @Test
    public void digestAuthTest() {

        RestAssured.given()
            .auth().digest("myUser", "myPassword")   
            .pathParam("qop", "auth")
            .pathParam("user", "myUser")
            .pathParam("passwd", "myPassword")
        .when()
            .get("https://httpbin.org/digest-auth/{qop}/{user}/{passwd}")
        .then()
            .statusCode(200)
            .assertThat()
            
            .header("Content-Type", containsString("application/json"))
            .body("authenticated", equalTo(true))
            .body("user", equalTo("myUser"))
            .log().all();
    }
}
