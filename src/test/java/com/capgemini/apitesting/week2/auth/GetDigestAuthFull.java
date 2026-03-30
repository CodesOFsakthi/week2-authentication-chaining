package com.capgemini.apitesting.week2.auth;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.*;

public class GetDigestAuthFull {

    @Test
    public void digestAuthFullTest() {

        RestAssured.given()
            .auth().digest("myUser", "myPassword")
            .pathParam("qop", "auth")
            .pathParam("user", "myUser")
            .pathParam("passwd", "myPassword")
            .pathParam("algorithm", "MD5")       // or SHA-256, SHA-512
            .pathParam("stale_after", 5)         // server will force re-auth after 5 requests
        .when()
            .get("https://httpbin.org/digest-auth/{qop}/{user}/{passwd}/{algorithm}/{stale_after}")
        .then()
            .statusCode(200)
            .assertThat()
            
            .header("Content-Type", containsString("application/json"))
            .body("authenticated", equalTo(true))
            .body("user", equalTo("myUser"))
            .log().all();
    }
}
