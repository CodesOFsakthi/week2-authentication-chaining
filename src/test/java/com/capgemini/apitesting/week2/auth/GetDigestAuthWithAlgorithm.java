package com.capgemini.apitesting.week2.auth;


import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.*;

public class GetDigestAuthWithAlgorithm {

    @Test
    public void digestAuthAlgorithmTest() {

        RestAssured.given()
            .auth().digest("myUser", "myPassword")
            .pathParam("qop", "auth")
            .pathParam("user", "myUser")
            .pathParam("passwd", "myPassword")
            .pathParam("algorithm", "MD5")   // or SHA-256, SHA-512
        .when()
            .get("https://httpbin.org/digest-auth/{qop}/{user}/{passwd}/{algorithm}")
        .then()
            .statusCode(200)
            .assertThat()
            
            .header("Content-Type", containsString("application/json"))
            .body("authenticated", equalTo(true))
            .body("user", equalTo("myUser"))
            .log().all();
    }
}
